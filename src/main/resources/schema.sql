CREATE TABLE shopping_list
(
    id        BIGINT GENERATED ALWAYS AS IDENTITY NOT NULL,
    version   BIGINT                              NOT NULL DEFAULT 0,
    public_id UUID                                NOT NULL,
    title     VARCHAR(300)                        NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (public_id)
);

CREATE TABLE shopping_list_item
(
    id               BIGINT GENERATED ALWAYS AS IDENTITY NOT NULL,
    version          BIGINT                              NOT NULL DEFAULT 0,
    shopping_list_id BIGINT                              NOT NULL,
    description      VARCHAR(300)                        NOT NULL DEFAULT '',
    quantity         INT                                 NOT NULL DEFAULT 1,
    picked           BOOL                                NOT NULL DEFAULT FALSE,
    PRIMARY KEY (id),
    FOREIGN KEY (shopping_list_id) REFERENCES shopping_list (id)
);
