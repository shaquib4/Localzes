#!/usr/bin/env python3
"""Static smoke check for screens migrated away from Kotlin synthetic views."""
import re
from pathlib import Path
from xml.etree import ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "app/src/main/java/com/localze/android"
LAYOUTS = ROOT / "app/src/main/res/layout"
ANDROID_ID = "{http://schemas.android.com/apk/res/android}id"
MIGRATED = (
    "MainActivity", "Continueas", "Verify", "Registerdetails",
    "Registerdetails_seller", "IntroSliderActivity", "Accounts", "AccountDetails",
    "PagerActivity",
)


def type_name(tag):
    if "." in tag:
        return tag
    if tag == "View":
        return "android.view.View"
    return f"android.widget.{tag}"


def verify_screen(name):
    source = (SOURCE / f"{name}.kt").read_text(encoding="utf-8")
    assert "kotlinx.android.synthetic" not in source, f"{name} still uses synthetics"
    layout = re.search(r"setContentView\(R.layout.(\w+)\)", source)
    assert layout, f"{name} must identify its layout"
    layout_name = layout.group(1)
    ids = {
        element.attrib[ANDROID_ID].split("/")[-1]: type_name(element.tag)
        for element in ET.parse(LAYOUTS / f"{layout_name}.xml").iter()
        if ANDROID_ID in element.attrib
    }
    bindings = re.findall(
        r"private val (\w+): ([\w.]+)\s+get\(\) = findViewById\(R.id.(\w+)\)",
        source,
    )
    assert bindings, f"{name} has no explicit view bindings"
    for property_name, declared_type, view_id in bindings:
        assert property_name == view_id, f"{name}: mismatched binding for {view_id}"
        assert view_id in ids, f"{name}: ID {view_id} absent from {layout_name}"
        assert declared_type == ids[view_id], (
            f"{name}: {view_id} declared as {declared_type}, layout has {ids[view_id]}"
        )
    return len(bindings)


if __name__ == "__main__":
    count = sum(verify_screen(name) for name in MIGRATED)
    print(f"Static Android view-ID smoke check passed ({count} mappings, {len(MIGRATED)} screens).")
