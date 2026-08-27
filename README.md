# TURAZ — korporativ sayt + admin panel

Şabran rayonu, Gəndob kəndindəki meyvə bağları şirkəti üçün ictimai sayt və idarəetmə paneli.
Tək Spring Boot tətbiqi: backend, Thymeleaf frontend və admin panel eyni layihədədir.

> **Diqqət:** repodakı bütün mətn, rəqəm və spesifikasiyalar **nümunə məlumatdır**.
> Real dəyərləri admin paneldən (Parametrlər / Məhsullar / Səhifələr) dəyişin.

---

## Texnologiyalar

| Layer | Seçim |
|---|---|
| Runtime | Java 21, Spring Boot 3.3 |
| Web | Spring MVC + Thymeleaf (SSR — SEO üçün) |
| Auth | Spring Security, form login, BCrypt, rol əsaslı icazə |
| DB | PostgreSQL 16 + Spring Data JPA |
| Migration | Flyway (`src/main/resources/db/migration`) |
| i18n | `messages_az / _en / _ru`, `?lang=` + cookie |
| Fayllar | disk storage → `/media/**` |
| Infra | Docker, docker-compose, GitHub Actions |

## Palitra

Açıq (light) palitra: fon `#FBFAF6`, solğun yaşıl bloklar `#EEF4E9`, mətn/başlıq tünd yaşıl `#1D3A2C`,
vurğu nar rəngi `#C4383D`. Bütün rənglər `static/css/site.css` və `admin.css` faylının başındakı
CSS dəyişənlərindədir — bir yerdən dəyişmək kifayətdir.

## Sürətli başlanğıc

### Docker ilə (tövsiyə olunur)

```bash
cp .env.example .env      # şifrələri dəyişin
docker compose up --build
```

Sayt: <http://localhost:8080> · Admin: <http://localhost:8080/admin>

### Lokal (Postgres artıq işləyirsə)

```bash
createdb turaz
export DB_URL=jdbc:postgresql://localhost:5432/turaz
export DB_USER=turaz DB_PASSWORD=turaz
mvn spring-boot:run
```

### İlk giriş

Baza boş olanda ilk admin hesabı avtomatik yaradılır:

```
e-poçt : admin@turaz.az        (TURAZ_ADMIN_EMAIL)
şifrə  : Turaz2026!            (TURAZ_ADMIN_PASSWORD)
```

**İlk girişdən sonra şifrəni dəyişin** — Admin → İstifadəçilər.

## Səhifələr

**İctimai:** `/` · `/mehsullar` · `/mehsullar/{slug}` · `/xeberler` · `/xeberler/{slug}` · `/haqqimizda` · `/qalereya` · `/elaqe`

**Admin** (`/admin`):

| Bölmə | URL | İcazə |
|---|---|---|
| İdarə paneli | `/admin` | ADMIN, EDITOR |
| Xəbərlər | `/admin/xeberler` | ADMIN, EDITOR |
| Məhsullar | `/admin/mehsullar` | ADMIN, EDITOR |
| Yığım təqvimi | `/admin/teqvim` | ADMIN, EDITOR |
| Qalereya | `/admin/qalereya` | ADMIN, EDITOR |
| Müraciətlər | `/admin/muracietler` | ADMIN, EDITOR |
| Səhifələr | `/admin/sehifeler` | ADMIN, EDITOR |
| İstifadəçilər | `/admin/istifadeciler` | **ADMIN** |
| Parametrlər | `/admin/parametrler` | **ADMIN** |

## Çoxdillilik

Hər kontent sətri üçün üç sütun: `title_az / title_en / title_ru`. Tərcümə boşdursa
avtomatik olaraq AZ versiyası göstərilir (`Lang.pick`). İnterfeys mətnləri
`messages_*.properties` faylındadır. Dil `?lang=en` ilə dəyişir və `TURAZ_LANG` cookie-də saxlanılır.

## Layihə strukturu

```
src/main/java/az/turaz/
├── config/       SecurityConfig, WebConfig (i18n + /media), DataSeeder
├── domain/       JPA entity-lər və enum-lar
├── repository/   Spring Data interfeysləri
├── service/      biznes məntiq (slug, upload, status)
├── security/     UserDetailsService
├── support/      Lang, Slugs
└── web/          public controller-lər + web/admin/ CRUD

src/main/resources/
├── db/migration/ V1__schema.sql, V2__seed.sql
├── templates/    layout/, public/, admin/
├── static/       css/, js/
└── messages_*.properties
```

## Deploy qeydləri

1. `THYMELEAF_CACHE=true` təyin edin (prod).
2. `uploads/` qovluğunu volume kimi bağlayın — şəkillər orada saxlanılır.
3. Nginx-i qarşıya qoyub HTTPS (Let's Encrypt) verin.
4. Postgres üçün ayrıca backup cədvəli qurun.
5. Adminə giriş IP və ya VPN ilə məhdudlaşdırıla bilər.

## Sonrakı addımlar

- [ ] Real şəkillər və mətnlər
- [ ] Müraciət gəldikdə e-poçt bildirişi (Spring Mail)
- [ ] sitemap.xml + robots.txt
- [ ] Testlər (`@WebMvcTest`, Testcontainers)
