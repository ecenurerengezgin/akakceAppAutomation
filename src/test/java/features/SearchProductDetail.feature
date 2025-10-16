Feature: Aranan Urunun Detay Sayfa Kontrolu

  Scenario: Aranan Urunun Detayindaki Buton Kontrolu
    Given Kullanici "Uygulamaya Hoşgeldin!" text gorurse loginsiz devam et
    When Arama kutusuna "Laptop" yaz ve ara
    And "Filtrele" butonuna tikla
    And Filtrele "Apple" degerleri sec
    And Filtrele "Bluetooth" degerleri sec
    Then Urunleri gor butonuna tikla
    And Siralama seceneklerinden "En Yüksek Fiyat" seçeneğini sec
    Then Listeleme ekraninda 10 urune tikla
    And Urun detay ekraninda saticiya git butonunun goruntulendigini dogrula
