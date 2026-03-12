-- Users
CREATE TABLE app_user (
    id          BIGSERIAL PRIMARY KEY,
    username    VARCHAR(255) NOT NULL UNIQUE,
    email       VARCHAR(255) NOT NULL UNIQUE,
    access_right VARCHAR(50) NOT NULL DEFAULT 'USER',
    created_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Tags
CREATE TABLE tag (
    id   BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    type VARCHAR(50)  NOT NULL
);

-- Articles
CREATE TABLE article (
    id              BIGSERIAL PRIMARY KEY,
    author_id       BIGINT      NOT NULL REFERENCES app_user(id),
    text            TEXT        NOT NULL,
    required_access VARCHAR(50) NOT NULL DEFAULT 'USER',
    created_at      TIMESTAMP   NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP   NOT NULL DEFAULT NOW(),
    search_vector   TSVECTOR GENERATED ALWAYS AS (to_tsvector('norwegian', text)) STORED
);

CREATE INDEX article_search_idx ON article USING GIN (search_vector);

-- Article ↔ Tag join table
CREATE TABLE article_tag (
    article_id BIGINT NOT NULL REFERENCES article(id) ON DELETE CASCADE,
    tag_id     BIGINT NOT NULL REFERENCES tag(id) ON DELETE CASCADE,
    PRIMARY KEY (article_id, tag_id)
);

-- Comments
CREATE TABLE comment (
    id         BIGSERIAL PRIMARY KEY,
    article_id BIGINT    NOT NULL REFERENCES article(id) ON DELETE CASCADE,
    author_id  BIGINT    NOT NULL REFERENCES app_user(id),
    text       TEXT      NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Statistics events
CREATE TABLE statistics_event (
    id         BIGSERIAL PRIMARY KEY,
    type       VARCHAR(50) NOT NULL,
    value      TEXT,
    created_at TIMESTAMP   NOT NULL DEFAULT NOW()
);
