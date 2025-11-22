-- базовые категории и роли
INSERT INTO roles (name) VALUES ('ROLE_USER') ON CONFLICT DO NOTHING;
INSERT INTO roles (name) VALUES ('ROLE_ADMIN') ON CONFLICT DO NOTHING;

INSERT INTO category (title) VALUES ('Sheets') ON CONFLICT DO NOTHING;
INSERT INTO category (title) VALUES ('Duvet Covers') ON CONFLICT DO NOTHING;
INSERT INTO category (title) VALUES ('Pillowcases') ON CONFLICT DO NOTHING;
INSERT INTO category (title) VALUES ('Bed Sets') ON CONFLICT DO NOTHING;
INSERT INTO category (title) VALUES ('Blankets') ON CONFLICT DO NOTHING;
INSERT INTO category (title) VALUES ('Protectors') ON CONFLICT DO NOTHING;

INSERT INTO brand (title) VALUES ('NoBrand') ON CONFLICT DO NOTHING;

-- Добавим демо-товар с картинкой
DO $$
BEGIN
  IF NOT EXISTS (SELECT 1 FROM product WHERE title='Cotton Sheet 160x200') THEN
    INSERT INTO product (title, price, quantity, brand_id, category_id, image_path)
    SELECT 'Cotton Sheet 160x200', 1990, 25, b.id, c.id, '/pic/linen_sheets.svg'
    FROM brand b CROSS JOIN category c
    WHERE b.title='NoBrand' AND c.title='Sheets';
  END IF;
END $$;
