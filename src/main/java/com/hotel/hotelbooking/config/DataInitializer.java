package com.hotel.hotelbooking.config;

import com.hotel.hotelbooking.entity.Hotel;
import com.hotel.hotelbooking.entity.Room;
import com.hotel.hotelbooking.repository.HotelRepository;
import com.hotel.hotelbooking.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(HotelRepository hotelRepository,
                                   RoomRepository roomRepository) {
        return args -> {

            // Add sample hotels
            if (hotelRepository.count() == 0) {

                Hotel h1 = new Hotel();
                h1.setName("Taj Hotel");
                h1.setLocation("Hyderabad");
                h1.setDescription("5-Star Luxury Hotel");
                h1.setPrice(5000);

                Hotel h2 = new Hotel();
                h2.setName("Grand Palace");
                h2.setLocation("Bangalore");
                h2.setDescription("Comfortable Family Hotel");
                h2.setPrice(3000);

                hotelRepository.save(h1);
                hotelRepository.save(h2);
            }

            // Add sample rooms
            if (roomRepository.count() == 0) {

                Room r1 = new Room();
                r1.setRoomType("Single Room");
                r1.setPrice(1500);
                r1.setAvailable(true);

                Room r2 = new Room();
                r2.setRoomType("Double Room");
                r2.setPrice(2500);
                r2.setAvailable(true);

                Room r3 = new Room();
                r3.setRoomType("Deluxe Room");
                r3.setPrice(4000);
                r3.setAvailable(true);

                roomRepository.save(r1);
                roomRepository.save(r2);
                roomRepository.save(r3);
            }
        };
    }
}