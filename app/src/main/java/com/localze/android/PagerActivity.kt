package com.localze.android

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter

class PagerActivity: AppCompatActivity() {

    private val tabs: com.google.android.material.tabs.TabLayout
        get() = findViewById(R.id.tabs)

    private val viewPager: androidx.viewpager.widget.ViewPager
        get() = findViewById(R.id.viewPager)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.view_pager)

        val adapter = MyViewPagerAdapter(supportFragmentManager)
        adapter.addFragment(SHOP() , "SHOP")
        adapter.addFragment(ITEM() , "ITEM")
        viewPager.adapter = adapter
        tabs.setupWithViewPager(viewPager)
    }

    class MyViewPagerAdapter (manager: FragmentManager) : FragmentPagerAdapter(manager) {

        private val fragmentList : MutableList<Fragment> = ArrayList()
        private val tittleList : MutableList<String> = ArrayList()

        override fun getItem(position: Int): Fragment {
         return fragmentList[position]
        }
        override fun getCount(): Int {
            return fragmentList.size
        }

        fun addFragment(fragment: Fragment, tittle:String){
             fragmentList.add(fragment)
            tittleList.add(tittle)
        }

        override fun getPageTitle(position: Int): CharSequence? {
            return tittleList[position]
        }

    }

    override fun onBackPressed() {
        val intent= Intent(this,Accounts::class.java)
        startActivity(intent)
        finish()
    }

}