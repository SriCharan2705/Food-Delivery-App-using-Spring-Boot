use app;

-- ===== HYDERABAD LOCATIONS (10) =====
INSERT INTO location (id, name, pin_code) VALUES
(1,'Banjara Hills',500034),
(2,'Jubilee Hills',500033),
(3,'Hitech City',500081),
(4,'Gachibowli',500032),
(5,'Kondapur',500084),
(6,'Begumpet',500016),
(7,'Kukatpally',500072),
(8,'Secunderabad',500003),
(9,'Charminar',500002),
(10,'Mehdipatnam',500028);

-- ===== HYDERABAD RESTAURANTS (30; 3 per location) =====
INSERT INTO restaurant (id, name, address, location_id) VALUES
-- Banjara Hills
(1,'Nizam’s Biryani House','Road No. 3, Banjara Hills',1),
(2,'Irani Chai Café','Rd No. 12, Banjara Hills',1),
(3,'Pearl City Tiffins','Rd No. 2, Banjara Hills',1),
-- Jubilee Hills
(4,'Spice of Deccan','Road No. 36, Jubilee Hills',2),
(5,'The Kebab Courtyard','Rd No. 45, Jubilee Hills',2),
(6,'Qubani & Coffee','Rd No. 10, Jubilee Hills',2),
-- Hitech City
(7,'Cyber Biryani Co.','Hitech City Main Rd',3),
(8,'Haleem Factory','Madhapur–Hitech Belt',3),
(9,'Irani Tea Station','Rajiv Gandhi Statue, Hitech',3),
-- Gachibowli
(10,'Gachibowli Grill','Wipro Circle, Gachibowli',4),
(11,'Deccan Dum Corner','Financial District',4),
(12,'Tiffin & Tales','ISB Rd, Gachibowli',4),
-- Kondapur
(13,'Kondapur Curry Club','Botanical Garden Rd',5),
(14,'Bamboo Biryani Hut','Kondapur Main Rd',5),
(15,'Haleem & More','Kothaguda X Rd',5),
-- Begumpet
(16,'Lakeview Meals','Near Necklace Rd, Begumpet',6),
(17,'Charcoal Charms','SP Rd, Begumpet',6),
(18,'Irani Delites','Begumpet Old Airport Rd',6),
-- Kukatpally
(19,'Kukatpally Kitchen','KPHB 6th Phase',7),
(20,'Metro Biryani Works','JNTU Signal',7),
(21,'Noodle Nukkad','Vivekananda Nagar',7),
-- Secunderabad
(22,'Secunderabad Spice Lane','S.D. Road',8),
(23,'Railway Haleem House','Near Station Rd',8),
(24,'Minerva Tiffins & Meals','Clock Tower Area',8),
-- Charminar
(25,'Charminar Kebab Ghar','Laad Bazaar',9),
(26,'Old City Biryani Point','Pathergatti',9),
(27,'Pista House Express','Near Mecca Masjid',9),
-- Mehdipatnam
(28,'Mehdipatnam Mess','Humayun Nagar',10),
(29,'Zafran & Zaiqa','Ring Rd, Mehdipatnam',10),
(30,'Chai–Osmania Café','Rethibowli',10);

-- ===== FOOD ITEMS (120; 4 per restaurant) =====
INSERT INTO food_item (id, name, veg, available, price, restaurant_id) VALUES
-- R1
(1,'Hyderabadi Chicken Biryani',0,1,320,1),
(2,'Mutton Biryani',0,1,380,1),
(3,'Double Ka Meetha',1,1,140,1),
(4,'Mirchi Ka Salan',1,1,120,1),
-- R2
(5,'Osmania Biscuit (6 pcs)',1,1,80,2),
(6,'Irani Chai',1,1,40,2),
(7,'Bun Maska',1,1,60,2),
(8,'Samosa',1,1,25,2),
-- R3
(9,'Idli Sambar',1,1,90,3),
(10,'Masala Dosa',1,1,130,3),
(11,'Upma',1,1,90,3),
(12,'Filter Coffee',1,1,70,3),
-- R4
(13,'Talawa Gosht',0,1,340,4),
(14,'Chicken Tikka',0,1,300,4),
(15,'Paneer Tikka',1,1,260,4),
(16,'Rumali Roti',1,1,25,4),
-- R5
(17,'Murgh Malai Kebab',0,1,320,5),
(18,'Seekh Kebab',0,1,300,5),
(19,'Veg Seekh',1,1,240,5),
(20,'Mint Raita',1,1,70,5),
-- R6
(21,'Qubani Ka Meetha',1,1,160,6),
(22,'Irani Chai',1,1,45,6),
(23,'Khari Biscuit',1,1,35,6),
(24,'Falooda',1,1,170,6),
-- R7
(25,'Special Dum Biryani',0,1,340,7),
(26,'Egg Biryani',0,1,260,7),
(27,'Veg Biryani',1,1,240,7),
(28,'Raita',1,1,60,7),
-- R8
(29,'Mutton Haleem',0,1,380,8),
(30,'Chicken Haleem',0,1,320,8),
(31,'Veg Haleem',1,1,260,8),
(32,'Sheermal',1,1,70,8),
-- R9
(33,'Irani Chai',1,1,35,9),
(34,'Lukhmi (2 pcs)',1,1,120,9),
(35,'Keema Samosa',0,1,140,9),
(36,'Kesar Chai',1,1,50,9),
-- R10
(37,'Tandoori Chicken',0,1,340,10),
(38,'Grilled Fish',0,1,380,10),
(39,'Veg Platter',1,1,320,10),
(40,'Jeera Rice',1,1,140,10),
-- R11
(41,'Dum Ka Murgh',0,1,340,11),
(42,'Khatti Dal',1,1,160,11),
(43,'Bagara Rice',1,1,160,11),
(44,'Onion Salad',1,1,40,11),
-- R12
(45,'Poori Bhaji',1,1,120,12),
(46,'Ghee Karam Dosa',1,1,140,12),
(47,'Idli–Wada Combo',1,1,130,12),
(48,'Badam Milk',1,1,90,12),
-- R13
(49,'Gutti Vankaya Curry',1,1,220,13),
(50,'Chicken Curry',0,1,280,13),
(51,'Jonna Rotte',1,1,40,13),
(52,'Curd Rice',1,1,110,13),
-- R14
(53,'Pot Biryani Veg',1,1,250,14),
(54,'Pot Biryani Chicken',0,1,320,14),
(55,'Raita',1,1,60,14),
(56,'Thums Up',1,1,40,14),
-- R15
(57,'Mutton Haleem',0,1,390,15),
(58,'Chicken 65',0,1,260,15),
(59,'Paratha',1,1,60,15),
(60,'Falooda',1,1,170,15),
-- R16
(61,'South Meals',1,1,240,16),
(62,'Curd Rice',1,1,110,16),
(63,'Lemon Rice',1,1,120,16),
(64,'Buttermilk',1,1,70,16),
-- R17
(65,'Charcoal Chicken',0,1,330,17),
(66,'Paneer Tikka',1,1,270,17),
(67,'Rumali Roti',1,1,25,17),
(68,'Mint Lemonade',1,1,110,17),
-- R18
(69,'Osmania Biscuit (6 pcs)',1,1,80,18),
(70,'Bun Maska',1,1,60,18),
(71,'Irani Chai',1,1,40,18),
(72,'Fruit Cake Slice',1,1,70,18),
-- R19
(73,'Special Chicken Biryani',0,1,320,19),
(74,'Veg Pulao',1,1,220,19),
(75,'Onion Raita',1,1,60,19),
(76,'Mineral Water',1,1,30,19),
-- R20
(77,'Kaju Chicken Biryani',0,1,360,20),
(78,'Egg Curry',0,1,180,20),
(79,'Butter Naan',1,1,50,20),
(80,'Jeera Rice',1,1,140,20),
-- R21
(81,'Veg Hakka Noodles',1,1,210,21),
(82,'Chicken Manchurian',0,1,260,21),
(83,'Veg Spring Roll',1,1,160,21),
(84,'Lemon Iced Tea',1,1,100,21),
-- R22
(85,'Mutton Biryani',0,1,380,22),
(86,'Chicken Fry Piece Biryani',0,1,340,22),
(87,'Bagara Baingan',1,1,160,22),
(88,'Phirni',1,1,120,22),
-- R23
(89,'Mutton Haleem',0,1,390,23),
(90,'Chicken Haleem',0,1,330,23),
(91,'Sheermal',1,1,70,23),
(92,'Irani Chai',1,1,40,23),
-- R24
(93,'Idli Vada',1,1,110,24),
(94,'Plain Dosa',1,1,90,24),
(95,'Poori Curry',1,1,130,24),
(96,'Filter Coffee',1,1,70,24),
-- R25
(97,'Boti Kebab',0,1,320,25),
(98,'Chicken Seekh',0,1,300,25),
(99,'Veg Seekh',1,1,240,25),
(100,'Naan',1,1,35,25),
-- R26
(101,'Old City Chicken Biryani',0,1,320,26),
(102,'Khichdi Keema',0,1,260,26),
(103,'Dalcha',1,1,160,26),
(104,'Falooda',1,1,170,26),
-- R27
(105,'Mutton Haleem',0,1,400,27),
(106,'Pathar Ka Gosht',0,1,360,27),
(107,'Sheermal',1,1,70,27),
(108,'Double Ka Meetha',1,1,140,27),
-- R28
(109,'Veg Meals',1,1,220,28),
(110,'Chicken Curry',0,1,280,28),
(111,'Chapati (2 pcs)',1,1,30,28),
(112,'Jeera Rice',1,1,140,28),
-- R29
(113,'Zafran Chicken Biryani',0,1,350,29),
(114,'Paneer Lababdar',1,1,260,29),
(115,'Butter Naan',1,1,50,29),
(116,'Lassi',1,1,90,29),
-- R30
(117,'Irani Chai',1,1,35,30),
(118,'Osmania Biscuit (6 pcs)',1,1,80,30),
(119,'Cutlet',1,1,70,30),
(120,'Sulemani Chai',1,1,30,30);

