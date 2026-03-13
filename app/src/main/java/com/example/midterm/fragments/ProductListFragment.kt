package com.example.midterm.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.midterm.R
import com.example.midterm.adapter.ProductAdapter
import com.example.midterm.model.Product

class ProductListFragment : Fragment(R.layout.fragment_second_list) {

    private val products = listOf(
        Product("Iphone", 500, "Engineering the impossible wasn't enough; we had to redefine it. The new iPhone 17 introduces a revolutionary titanium architecture that is remarkably thin yet incredibly durable. Powered by the all-new A19 Pro chip, it delivers desktop-class performance in a silhouette that feels almost weightless in your hand. From the stunning 120Hz ProMotion display with its new scratch-resistant outer layer to a battery that defies physics by lasting all day, this isn't just an upgrade—it’s the new standard for what a smartphone can be.", R.drawable.aiphone),
        Product("Laptop", 1200, "The new MacBook Pro, powered by the M5 Max chip, isn't just a laptop—it’s a portable supercomputer. Engineered for the most demanding workflows, it offers a \$50\\%\$ leap in neural processing for real-time AI rendering and seamless 8K video editing. The ultra-vivid Tandem OLED display delivers deeper blacks and a peak brightness of 2000 nits, making it the most color-accurate screen ever put on a mobile device. With a redesigned thermal system that remains silent under pressure and a battery life that now reaches 24 hours, you can finally leave the charger behind. This is the ultimate tool for those who build the future.", R.drawable.macbook),
        Product("Headphones", 150, "Experience sound like never before with the completely redesigned H3 chip. The AirPods Pro 3 introduce Neural Noise Cancellation, which intelligently filters out background chaos while crystalizing the voices that matter to you. For the first time, integrated biometric sensors track your heart rate and body temperature, turning your earbuds into a subtle health companion. With Lossless Audio over a ultra-low-latency wireless connection and a new \"Find My\" case that charges via magnetic resonance, these aren't just headphones—they are an essential extension of your digital life.", R.drawable.airpods_pro),
        Product("Keyboard", 80, "Type with a level of tactile feedback you’ve never felt before. The 2026 Magic Keyboard features Dynamic Haptic Keys, where each stroke provides a subtle, physical \"click\" sensation that can be customized to your preference. The ultra-low profile design mimics the feel of mechanical switches without the bulk, while the Smart Backlighting adjusts to your environment’s color temperature in real-time. Crafted from a single sheet of recycled aerospace-grade aluminum and featuring a massive Force Touch trackpad, it transforms your iPad or Mac setup into a professional workstation. It’s not just about typing; it’s about the feel of total control.", R.drawable.iphone_keyboard)
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val adapter = ProductAdapter(products) { product ->
            val bundle = Bundle()
            bundle.putString("name", product.name)
            bundle.putInt("price", product.price)
            bundle.putString("description", product.description)
            bundle.putInt("image", product.image)
            findNavController().navigate(
                R.id.action_productListFragment_to_productDetailFragment,
                bundle
            )
        }
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }
}