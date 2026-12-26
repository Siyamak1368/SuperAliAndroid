package ir.superali.shop

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private var cartCount = 0
    private lateinit var cartButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(18, 105, 75)
        window.navigationBarColor = Color.rgb(18, 105, 75)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(246, 248, 247))
            layoutDirection = View.LAYOUT_DIRECTION_RTL
        }
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 22, 20, 18)
            setBackgroundColor(Color.rgb(18, 105, 75))
        }
        header.addView(label("سوپرمارکت علی", 25, Color.WHITE, true))
        header.addView(label("خرید آسان، سریع و غیرحضوری", 14, Color.WHITE, false))
        page.addView(header)

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 24)
        }
        content.addView(label("سلام! به فروشگاه ما خوش آمدید", 18, Color.rgb(35, 48, 43), true))
        content.addView(label("محصولات موردنیازتان را انتخاب کنید و سفارش خود را ثبت کنید.", 13, Color.DKGRAY, false))
        content.addView(section("دسته‌بندی کالاها"))
        val categories = listOf("🍎 میوه و سبزیجات", "🥛 لبنیات", "🥤 نوشیدنی", "🍞 نان و صبحانه", "🍚 مواد غذایی", "🧼 شوینده و بهداشتی")
        categories.chunked(2).forEach { pair ->
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            pair.forEach { name -> row.addView(chip(name), LinearLayout.LayoutParams(0, 54, 1f).apply { setMargins(4, 4, 4, 4) }) }
            if (pair.size == 1) row.addView(TextView(this), LinearLayout.LayoutParams(0, 54, 1f))
            content.addView(row)
        }
        content.addView(section("پیشنهادهای فروشگاه"))
        content.addView(label("برای شروع، چند نمونه کالا در فروشگاه قرار داده‌ایم. فهرست و قیمت‌ها بعداً از پنل فروشگاه مدیریت می‌شوند.", 12, Color.GRAY, false))
        listOf("آبمیوه خانواده", "شیر کم‌چرب", "روغن مایع", "برنج ایرانی").forEachIndexed { index, item ->
            val price = listOf("۸۵٬۰۰۰", "۳۸٬۰۰۰", "۱۶۵٬۰۰۰", "۱٬۲۵۰٬۰۰۰")[index]
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(14, 12, 14, 12)
                setBackgroundColor(Color.WHITE)
                elevation = 2f
            }
            val info = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            info.addView(label(item, 16, Color.rgb(35, 48, 43), true))
            info.addView(label("قیمت نمونه: $price ریال", 13, Color.GRAY, false))
            card.addView(info, LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
            val add = Button(this).apply {
                text = "افزودن"
                setOnClickListener { cartCount++; updateCart(); Toast.makeText(this@MainActivity, "$item به سبد اضافه شد", Toast.LENGTH_SHORT).show() }
            }
            card.addView(add)
            content.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { setMargins(0, 6, 0, 6) })
        }
        content.addView(section("تخفیف‌های ویژه"))
        content.addView(promo("🎒 تخفیف ویژه دانش‌آموزان", "با ارائه شرایط احراز، از تخفیف مخصوص دانش‌آموزان استفاده کنید.", Color.rgb(232, 244, 255)))
        content.addView(promo("🌷 تخفیف ویژه بازنشستگان", "برای قدردانی از بازنشستگان، تخفیف اختصاصی در نظر گرفته می‌شود.", Color.rgb(255, 242, 232)))
        content.addView(label("فاکتور خرید پس از پرداخت برای خریدار قابل دریافت خواهد بود.", 13, Color.rgb(18, 105, 75), true))
        scroll.addView(content)
        page.addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        cartButton = Button(this).apply {
            text = "سبد خرید (۰)"
            setOnClickListener { Toast.makeText(this@MainActivity, "تعداد کالاهای انتخاب‌شده: $cartCount", Toast.LENGTH_LONG).show() }
        }
        page.addView(cartButton)
        setContentView(page)
    }

    private fun label(value: String, size: Int, color: Int, bold: Boolean): TextView = TextView(this).apply {
        text = value
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
        gravity = Gravity.RIGHT
        setPadding(2, 5, 2, 5)
    }

    private fun section(value: String) = label(value, 18, Color.rgb(18, 105, 75), true).apply { setPadding(2, 22, 2, 8) }
    private fun chip(value: String) = TextView(this).apply {
        text = value; textSize = 14f; gravity = Gravity.CENTER
        setTextColor(Color.rgb(35, 48, 43)); setBackgroundColor(Color.WHITE)
    }
    private fun promo(title: String, detail: String, color: Int) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL; setPadding(14, 12, 14, 12); setBackgroundColor(color)
        addView(label(title, 16, Color.rgb(35, 48, 43), true))
        addView(label(detail, 12, Color.DKGRAY, false))
    }.also { it.layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { setMargins(0, 5, 0, 5) } }

    private fun updateCart() { cartButton.text = "سبد خرید ($cartCount)" }
}
