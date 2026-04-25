ALTER TABLE payments
    ALTER COLUMN sender_id TYPE UUID USING sender_id::UUID,
    ALTER COLUMN recipient_id TYPE UUID USING recipient_id::UUID;