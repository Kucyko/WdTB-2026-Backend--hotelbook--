-- P2: druga rezerwacja CONFIRMED Anny Kowalskiej (guest_id = 1), żeby sprawdzić, że gość pojawia się tylko raz
insert into reservation (reservation_number, check_in, check_out, guests_count, total_price, status, guest_id, room_id)
values ('HB-2026-0005', '2027-01-10', '2027-01-12', 2, 780.00, 'CONFIRMED', 1, 3);