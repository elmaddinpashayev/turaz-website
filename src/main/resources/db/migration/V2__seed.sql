-- Baslangic melumatlari. DIQQET: burdaki reqemler numunedir,
-- real deyerleri admin paneldən (Parametrler / Mehsullar) deyisin.

INSERT INTO site_settings (created_at, updated_at, setting_key, setting_value, label) VALUES
 (now(), now(), 'company.name',        'TURAZ MMC',                                  'Şirkətin adı'),
 (now(), now(), 'company.tagline',     'Meyvə bağları',                              'Loqonun altındakı yazı'),
 (now(), now(), 'company.since',       '1997',                                       'Fəaliyyətə başlama ili'),
 (now(), now(), 'contact.address.az',  'Gəndob kəndi, Şabran rayonu, Azərbaycan',    'Ünvan (AZ)'),
 (now(), now(), 'contact.address.en',  'Gandob village, Shabran, Azerbaijan',        'Ünvan (EN)'),
 (now(), now(), 'contact.address.ru',  'село Гяндоб, Шабранский район, Азербайджан', 'Ünvan (RU)'),
 (now(), now(), 'contact.phone',       '+994 00 000 00 00',                          'Telefon'),
 (now(), now(), 'contact.email',       'ixrac@turaz.az',                             'E-poçt'),
 (now(), now(), 'contact.hours',       'B.e – Şən · 09:00 – 18:00',                  'İş saatları'),
 (now(), now(), 'contact.coordinates', '41°12'' N / 48°58'' E',                      'Koordinatlar'),
 (now(), now(), 'social.facebook',     '',                                           'Facebook linki'),
 (now(), now(), 'social.instagram',    '',                                           'Instagram linki'),
 (now(), now(), 'social.linkedin',     '',                                           'LinkedIn linki'),
 (now(), now(), 'stat.hectares',       '520',                                        'Bağ sahəsi (ha)'),
 (now(), now(), 'stat.crops',          '6',                                          'Meyvə növü sayı'),
 (now(), now(), 'stat.storage',        '4200',                                       'Soyuducu anbar tutumu (ton)'),
 (now(), now(), 'stat.markets',        '9',                                          'İxrac bazarı sayı');

INSERT INTO page_contents (created_at, updated_at, page_key, title_az, title_en, title_ru, body_az, body_en, body_ru) VALUES
 (now(), now(), 'about',
  'Bir kənddə başlayan bağçılıq işi',
  'A fruit-growing business rooted in one village',
  'Садоводческое дело, начавшееся в одном селе',
  'TURAZ Şabran rayonunun Gəndob kəndində qurulub. Şirkət intensiv bağçılıq, meyvənin soyuducuda saxlanması, çeşidlənməsi və ixracı ilə məşğuldur. Mövsümdə yüzlərlə yerli sakin bağlarda işləyir.',
  'TURAZ was founded in the village of Gandob, Shabran district. The company runs intensive orchards, cold storage, grading and export operations. Hundreds of local residents work in the orchards during the season.',
  'TURAZ основан в селе Гяндоб Шабранского района. Компания занимается интенсивным садоводством, холодильным хранением, сортировкой и экспортом фруктов.'),
 (now(), now(), 'quality',
  'Sənəd və standartlar',
  'Certifications and standards',
  'Сертификаты и стандарты',
  'Hər partiya fitosanitar sertifikat və laboratoriya protokolu ilə müşayiət olunur. Qablaşdırma partiya nömrəsi ilə izlənilə bilir.',
  'Every lot ships with a phytosanitary certificate and a laboratory report. Packaging is traceable by lot number.',
  'Каждая партия сопровождается фитосанитарным сертификатом и лабораторным протоколом.');

INSERT INTO products (created_at, updated_at, slug, name_az, name_en, name_ru,
                      description_az, description_en, description_ru,
                      varieties, caliber, brix, packaging, storage_conditions, pallet_weight,
                      accent_color, sort_order, active) VALUES
 (now(), now(), 'nar', 'Nar', 'Pomegranate', 'Гранат',
  'Gülöyşə və Bala Mürsəl sortları. Qabığı nazik, dənəsi tünd — uzun daşınmaya davamlı.',
  'Guloysha and Bala Mursal varieties. Thin skin, dark arils, suited to long transit.',
  'Сорта Гюлейша и Бала Мюрсель. Тонкая кожура, тёмные зёрна.',
  'Gülöyşə, Bala Mürsəl', '250–600 q', '15–17', '5 / 10 kq karton', '+4 °C, 90% RH', '1 080 kq', '#C4383D', 1, TRUE),
 (now(), now(), 'alma', 'Alma', 'Apple', 'Яблоко',
  'Gala, Golden Delicious, Fuji. Sıx əkin sistemi, damcı suvarma, əl ilə yığım.',
  'Gala, Golden Delicious, Fuji. High-density planting, drip irrigation, hand picking.',
  'Гала, Голден Делишес, Фуджи. Интенсивная посадка, капельный полив.',
  'Gala, Golden Delicious, Fuji', '65–85 mm', '12–14', '13 / 18 kq karton', '0…+2 °C, ULO', '1 200 kq', '#4E9E63', 2, TRUE),
 (now(), now(), 'heyva', 'Heyva', 'Quince', 'Айва',
  'Ətirli yerli sortlar, oktyabr–noyabr yığımı, emal və təzə satış üçün.',
  'Aromatic local varieties, harvested October–November, for fresh sale and processing.',
  'Ароматные местные сорта, сбор в октябре–ноябре.',
  'Yerli seleksiya', '200–450 q', '13–15', '8 kq karton', '0…+1 °C', '960 kq', '#DFA23C', 3, TRUE),
 (now(), now(), 'nektarin', 'Nektarin', 'Nectarine', 'Нектарин',
  'İyul–avqust pəncərəsi, ön soyutma ilə eyni gün anbara.',
  'July–August window, pre-cooled and stored the same day.',
  'Окно июль–август, предварительное охлаждение в тот же день.',
  'Erkən və orta sortlar', 'A / AA', '11–13', '4 kq lotoq', '0…+1 °C', '720 kq', '#E2874E', 4, TRUE),
 (now(), now(), 'uzum', 'Süfrə üzümü', 'Table grapes', 'Столовый виноград',
  'Salxım üzümü, SO₂ pedli qablaşdırma.',
  'Bunch grapes packed with SO2 pads.',
  'Гроздевой виноград, упаковка с SO2-подложкой.',
  'Yerli və introduksiya sortları', '400–800 q salxım', '16–18', '5 kq karton', '0…+1 °C', '840 kq', '#8464B0', 5, TRUE),
 (now(), now(), 'gilas', 'Gilas', 'Cherry', 'Черешня',
  'May–iyun, hava yolu ilə də göndərişə uyğun.',
  'May–June, also suitable for air freight.',
  'Май–июнь, подходит и для авиаперевозки.',
  'Erkən sortlar', '24–30 mm', '16–20', '5 kq karton', '0…+1 °C', '600 kq', '#D2555F', 6, TRUE);

INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 5, 6, 1 FROM products WHERE slug = 'gilas';
INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 7, 8, 2 FROM products WHERE slug = 'nektarin';
INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 8, 10, 3 FROM products WHERE slug = 'alma';
INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 8, 9, 4 FROM products WHERE slug = 'uzum';
INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 9, 11, 5 FROM products WHERE slug = 'nar';
INSERT INTO harvest_windows (created_at, updated_at, product_id, start_month, end_month, sort_order)
SELECT now(), now(), id, 10, 11, 6 FROM products WHERE slug = 'heyva';

INSERT INTO news_posts (created_at, updated_at, slug, title_az, title_en, title_ru,
                        summary_az, summary_en, summary_ru, body_az, body_en, body_ru,
                        category, status, published_at) VALUES
 (now(), now(), 'nar-yigimi-basladi', 'Nar yığımı başladı', 'Pomegranate harvest has started', 'Начался сбор граната',
  'Gəndobdakı nar bağlarında bu il yığım bir həftə tez başlayıb.',
  'Harvest in the Gandob pomegranate orchards started a week earlier this year.',
  'Сбор в гранатовых садах Гяндоба начался на неделю раньше.',
  'Bu mövsüm nar bağlarında yığım işlərinə erkən start verilib. Məhsul yığıldıqdan sonra dörd saat ərzində soyuducu anbara çatdırılır.',
  'Harvesting started early this season. Fruit reaches the cold store within four hours of picking.',
  'Сбор начался раньше обычного. Плоды попадают в холодильник в течение четырёх часов.',
  'Yığım', 'PUBLISHED', CURRENT_DATE - 5),
 (now(), now(), 'ilk-alma-partiyasi', 'İlk alma partiyası yola salındı', 'First apple shipment dispatched', 'Отправлена первая партия яблок',
  'Gala sortu üzrə mövsümün ilk soyuducu konteyneri yükləndi.',
  'The first refrigerated container of the season was loaded with Gala apples.',
  'Загружен первый рефконтейнер сезона с яблоками сорта Гала.',
  'Mövsümün ilk ixrac partiyası çeşidləmə xəttindən keçdikdən sonra soyuducu konteynerə yüklənib.',
  'The first export lot of the season was graded and loaded into a reefer container.',
  'Первая экспортная партия сезона отсортирована и загружена в рефконтейнер.',
  'İxrac', 'PUBLISHED', CURRENT_DATE - 20),
 (now(), now(), 'yeni-cesidleme-xetti', 'Yeni çeşidləmə xətti quraşdırıldı', 'New grading line installed', 'Установлена новая сортировочная линия',
  'Saatda 8 ton məhsulu kalibr və rəngə görə ayıran optik xətt işə salındı.',
  'An optical line grading 8 tonnes per hour by size and colour is now running.',
  'Запущена оптическая линия производительностью 8 тонн в час.',
  'Yeni xətt meyvəni kalibr, rəng və səth qüsurlarına görə ayırır.',
  'The new line separates fruit by size, colour and surface defects.',
  'Новая линия сортирует плоды по калибру, цвету и дефектам.',
  'İnvestisiya', 'PUBLISHED', CURRENT_DATE - 45),
 (now(), now(), 'movsumi-isci-qebulu', 'Mövsümi işçi qəbulu elan olunur', 'Seasonal hiring announced', 'Объявлен набор сезонных работников',
  'Yığım mövsümü üçün müvəqqəti iş yerləri açılır.',
  'Temporary positions open for the harvest season.',
  'Открыты временные вакансии на сезон сбора.',
  'Ətraflı məlumat üçün əlaqə bölməsindən müraciət edə bilərsiniz.',
  'Contact us through the contact form for details.',
  'Подробности — через форму обратной связи.',
  'Elan', 'DRAFT', CURRENT_DATE);
