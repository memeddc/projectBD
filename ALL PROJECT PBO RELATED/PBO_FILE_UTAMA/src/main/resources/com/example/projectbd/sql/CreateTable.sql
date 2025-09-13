DROP TABLE IF EXISTS add_ons, beverage, cashier, category_bev, membership, "order",
order_detail, payment, price_add_ons, price_bev, promo, size_add_ons, size_bev CASCADE;

CREATE TABLE add_ons (
    id_addons serial primary key,
    name_addons VARCHAR(50) NOT NULL,
	status_aktif int default 1
);

CREATE TABLE size_add_ons (
    id_size_ao serial primary key,
    size_ao    VARCHAR(15) NOT NULL,
	status_aktif int default 1
);

CREATE TABLE size_bev (
    id_size_bev serial primary key,
    size_bev    VARCHAR(15) NOT NULL,
	status_aktif   int default 1
);

CREATE TABLE category_bev (
    id_category    serial primary key,
    category_name  VARCHAR(50) NOT NULL,
	status_aktif int default 1
);

CREATE TABLE beverage (
    id_beverage              serial primary key,
    name_beverage            VARCHAR(50) NOT NULL,
    category_bev_id_category INT NOT NULL,
	status_aktif int default 1,
	foreign key (category_bev_id_category) references category_bev(id_category)
);

CREATE TABLE cashier (
    id_cashier   serial primary key,
    name_cashier VARCHAR(100) NOT NULL,
	username     varchar(100) not null,
	"password"   varchar(50) not null,
	status_aktif int default 1
);

CREATE TABLE membership (
    id_member    serial primary key,
    member_name  VARCHAR(200) NOT NULL,
    phone_number VARCHAR(15) UNIQUE NOT NULL,
    total_point  INT DEFAULT 0 NOT NULL,
	status_aktif int default 1
);

CREATE TABLE payment (
    id_payment     serial primary key,
    payment_type   VARCHAR(50) NOT NULL,
    status_aktif   int default 1
);

CREATE TABLE price_add_ons (
    id_price_ao             serial primary key,
    price_ao                INTEGER NOT NULL,
    add_ons_id_addons       INTEGER NOT NULL,
    size_add_ons_id_size_ao INTEGER NOT NULL,
	status_aktif   int default 1,
	foreign key (size_add_ons_id_size_ao) references size_add_ons(id_size_ao)
);

CREATE TABLE price_bev (
	id_price_bev         serial primary key,
	price_bev            INTEGER NOT NULL,
    beverage_id_beverage INTEGER NOT NULL,
    size_bev_id_size_bev INTEGER NOT NULL,
	status_aktif   int default 1,
	foreign key (beverage_id_beverage) references beverage(id_beverage),
	foreign key (size_bev_id_size_bev) references size_bev(id_size_bev)
);


CREATE TABLE promo (
    id_promo     serial primary key,
    promo_name   VARCHAR(100) NOT NULL,
	start_date	 DATE NOT NULL,
	end_date	 DATE NOT NULL,
    discount_pct FLOAT NOT NULL,
	beverage_id_beverage INT,
	category_bev_id_category INT,
	payment_id_payment INT,
	status_aktif   int default 1,
	foreign key (beverage_id_beverage) references beverage(id_beverage),
	foreign key (category_bev_id_category) references category_bev(id_category),
	foreign key (payment_id_payment) references payment(id_payment)
);

CREATE TABLE "order" (
    number_order         serial primary key,
    cust_name            VARCHAR(200) NOT NULL,
    "date"               DATE default current_date not null,
    time                 time default current_time NOT NULL,
    total_price          INTEGER NOT NULL,
    change               INTEGER,
    point                INTEGER,
    cashier_id_cashier   INTEGER NOT NULL,
    payment_id_payment   INTEGER NOT NULL,
	payment_amount       INTEGER NOT NULL,
    membership_id_member INTEGER,
	status_aktif 			  int default 1,
	foreign key (cashier_id_cashier) references cashier(id_cashier),
	foreign key (payment_id_payment) references payment(id_payment),
	foreign key (membership_id_member) references membership(id_member)
);


CREATE TABLE order_detail (
    id_detail                 serial primary key,
    jumlah                    INTEGER NOT NULL,
    note                      VARCHAR(200),
    price_bev_after_disc      INTEGER NOT NULL,
	price_ao  				  INTEGER,
	disc_bev_amount			  INTEGER,
	promo_id_promo            INTEGER,
    order_number_order        INTEGER NOT NULL,
    price_bev_id_price_bev    INTEGER NOT NULL,
    price_add_ons_id_price_ao INTEGER,
	status_aktif 			  int default 1,
	foreign key (order_number_order) references "order"(number_order),
	foreign key (price_bev_id_price_bev) references price_bev(id_price_bev),
	foreign key (price_add_ons_id_price_ao) references price_add_ons(id_price_ao),
	foreign key (promo_id_promo) references promo(id_promo)
);