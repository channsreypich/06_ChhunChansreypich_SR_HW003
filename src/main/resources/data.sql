INSERT INTO venues (venue_name, location) VALUES
                                              ('Phnom Penh co,ltd', 'Phnom Penh'),
                                              ('Siem Reap Hall', 'Siem Reap'),
                                              ('Battambang Eco Hall', 'Battambang');
INSERT INTO events (event_name, event_date, venue_id) VALUES
                                                          ('Tech Conference 2026', '2026-04-10', 1),
                                                          ('Startup Pitch Day', '2026-05-15', 1),
                                                          ('Music Festival', '2026-06-20', 2),
                                                          ('Art Exhibition', '2026-07-05', 3);


INSERT INTO attendees (attendee_name, email) VALUES
                                                 ('Tha Daro', 'thadaro@gmail.com'),
                                                 ('Sok Theary', 'theary@gmail.com'),
                                                 ('Lim Dana', 'dana@gmail.com'),
                                                 ('Chan Sreypich', 'sreypich@gmail.com'),
                                                 ('John Doe', 'john@gmail.com');

INSERT INTO event_attendee (attendee_id, event_id) VALUES
                                                       (1, 1),
                                                       (2, 1),
                                                       (3, 2),
                                                       (4, 3),
                                                       (5, 4),
                                                       (1, 2),
                                                       (2, 3);