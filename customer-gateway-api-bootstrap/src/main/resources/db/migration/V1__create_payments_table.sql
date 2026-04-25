CREATE TABLE payments (
    id              UUID            NOT NULL,
    amount          NUMERIC(19, 4)  NOT NULL,
    currency        CHAR(3)         NOT NULL,
    sender_id       VARCHAR(255)    NOT NULL,
    recipient_id    VARCHAR(255)    NOT NULL,
    description     VARCHAR(255),
    status          VARCHAR(50)     NOT NULL,
    created_at      TIMESTAMPTZ     NOT NULL,

    CONSTRAINT pk_payments PRIMARY KEY (id)
);