use `user`;

START TRANSACTION;

INSERT INTO `user` (id, name, mobile_no, address) VALUES
(1,'Arjun Reddy','9876543201','Flat 12B, Road No 3, Banjara Hills, Hyderabad'),
(2,'Priya Sharma','9876543202','Plot 45, Kavuri Hills, Jubilee Hills, Hyderabad'),
(3,'Rahul Verma','9876543203','A-104, Cyber Towers, Hitech City, Hyderabad'),
(4,'Sneha Iyer','9876543204','Villa 7, Gachibowli Financial District, Hyderabad'),
(5,'Vikram Singh','9876543205','503, Botanical Garden Rd, Kondapur, Hyderabad'),
(6,'Ananya Gupta','9876543206','201, S P Road, Begumpet, Hyderabad'),
(7,'Rohit Nair','9876543207','KPHB 6th Phase, Kukatpally, Hyderabad'),
(8,'Neha Jain','9876543208','S.D. Road, Secunderabad, Hyderabad'),
(9,'Imran Khan','9876543209','Laad Bazaar, Charminar, Hyderabad'),
(10,'Meera Menon','9876543210','Rethibowli, Mehdipatnam, Hyderabad'),
(11,'Karan Malhotra','9876543211','Rd No 12, Banjara Hills, Hyderabad'),
(12,'Divya Rao','9876543212','Rd No 36, Jubilee Hills, Hyderabad'),
(13,'Sandeep Reddy','9876543213','Madhapur Main Rd, Hitech City, Hyderabad'),
(14,'Pooja Patel','9876543214','Wipro Circle, Gachibowli, Hyderabad'),
(15,'Aman Joshi','9876543215','Kothaguda X Rd, Kondapur, Hyderabad'),
(16,'Ishita Bose','9876543216','Necklace Rd, Begumpet, Hyderabad'),
(17,'Varun Agarwal','9876543217','JNTU Signal, Kukatpally, Hyderabad'),
(18,'Ritika Kulkarni','9876543218','Clock Tower Area, Secunderabad, Hyderabad'),
(19,'Ayesha Begum','9876543219','Near Mecca Masjid, Charminar, Hyderabad'),
(20,'Tarun Das','9876543220','Humayun Nagar, Mehdipatnam, Hyderabad');

COMMIT;
