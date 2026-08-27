-- TURAZ korporativ sayti - ilk sxem

CREATE TABLE users (
    id            BIGSERIAL PRIMARY KEY,
    created_at    TIMESTAMPTZ  NOT NULL,
    updated_at    TIMESTAMPTZ  NOT NULL,
    email         VARCHAR(160) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    full_name     VARCHAR(120) NOT NULL,
    role          VARCHAR(20)  NOT NULL,
    enabled       BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE news_posts (
    id           BIGSERIAL PRIMARY KEY,
    created_at   TIMESTAMPTZ  NOT NULL,
    updated_at   TIMESTAMPTZ  NOT NULL,
    slug         VARCHAR(140) NOT NULL UNIQUE,
    title_az     VARCHAR(220) NOT NULL,
    title_en     VARCHAR(220),
    title_ru     VARCHAR(220),
    summary_az   VARCHAR(600),
    summary_en   VARCHAR(600),
    summary_ru   VARCHAR(600),
    body_az      TEXT,
    body_en      TEXT,
    body_ru      TEXT,
    category     VARCHAR(60),
    cover_image  VARCHAR(255),
    status       VARCHAR(20)  NOT NULL,
    published_at DATE
);
CREATE INDEX idx_news_status_date ON news_posts (status, published_at DESC);

CREATE TABLE products (
    id                 BIGSERIAL PRIMARY KEY,
    created_at         TIMESTAMPTZ  NOT NULL,
    updated_at         TIMESTAMPTZ  NOT NULL,
    slug               VARCHAR(140) NOT NULL UNIQUE,
    name_az            VARCHAR(160) NOT NULL,
    name_en            VARCHAR(160),
    name_ru            VARCHAR(160),
    description_az     TEXT,
    description_en     TEXT,
    description_ru     TEXT,
    varieties          VARCHAR(200),
    caliber            VARCHAR(80),
    brix               VARCHAR(60),
    packaging          VARCHAR(120),
    storage_conditions VARCHAR(120),
    pallet_weight      VARCHAR(60),
    cover_image        VARCHAR(255),
    accent_color       VARCHAR(20),
    sort_order         INTEGER      NOT NULL DEFAULT 0,
    active             BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE TABLE harvest_windows (
    id          BIGSERIAL PRIMARY KEY,
    created_at  TIMESTAMPTZ NOT NULL,
    updated_at  TIMESTAMPTZ NOT NULL,
    product_id  BIGINT      NOT NULL REFERENCES products (id),
    start_month INTEGER     NOT NULL,
    end_month   INTEGER     NOT NULL,
    sort_order  INTEGER     NOT NULL DEFAULT 0
);

CREATE TABLE gallery_images (
    id         BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMPTZ  NOT NULL,
    updated_at TIMESTAMPTZ  NOT NULL,
    file_name  VARCHAR(255) NOT NULL,
    caption_az VARCHAR(200),
    caption_en VARCHAR(200),
    caption_ru VARCHAR(200),
    album      VARCHAR(60),
    sort_order INTEGER      NOT NULL DEFAULT 0
);

CREATE TABLE page_contents (
    id         BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL,
    page_key   VARCHAR(60) NOT NULL UNIQUE,
    title_az   VARCHAR(220),
    title_en   VARCHAR(220),
    title_ru   VARCHAR(220),
    body_az    TEXT,
    body_en    TEXT,
    body_ru    TEXT
);

CREATE TABLE contact_messages (
    id               BIGSERIAL PRIMARY KEY,
    created_at       TIMESTAMPTZ  NOT NULL,
    updated_at       TIMESTAMPTZ  NOT NULL,
    name             VARCHAR(140) NOT NULL,
    company          VARCHAR(160),
    email            VARCHAR(160) NOT NULL,
    phone            VARCHAR(40),
    product_interest VARCHAR(120),
    message          TEXT         NOT NULL,
    status           VARCHAR(20)  NOT NULL,
    admin_note       TEXT
);
CREATE INDEX idx_messages_status ON contact_messages (status, created_at DESC);

CREATE TABLE site_settings (
    id            BIGSERIAL PRIMARY KEY,
    created_at    TIMESTAMPTZ NOT NULL,
    updated_at    TIMESTAMPTZ NOT NULL,
    setting_key   VARCHAR(80) NOT NULL UNIQUE,
    setting_value TEXT,
    label         VARCHAR(200)
);
