package org.example

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.jsoup.select.Elements


fun main() {
    val doc: Document = Jsoup.connect("https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/").get()
    println(doc.title())
    val citates: Elements = doc.select(".sc-1vlzmga-2 div.sc-2aegk7-2")
    println(citates)
    for (element in citates) {
        println(element.text())
    }
}