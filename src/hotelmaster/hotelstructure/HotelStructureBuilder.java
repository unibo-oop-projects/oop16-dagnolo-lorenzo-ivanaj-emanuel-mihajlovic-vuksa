package hotelmaster.hotelstructure;

import hotelmaster.pricing.PriceDescriber;

/**
 * Builds a new HotelStructure through the Builder Pattern.
 */
public interface HotelStructureBuilder {
    /*
     * TODO: define a "setDataSource()" function
     */
    /**
     * Sets the number of floors for the new hotel. Each floor has the same amount of rooms.
     * @param floors the amount of floors in the hotel
     * @return function pattern - this function returns the object itself 
     */
    HotelStructureBuilder setFloors(int floors);
    /**
     * Sets the number of rooms per floor.
     * @param rooms the amount of rooms per floor
     * @return function pattern - this function returns the object itself
     */
    HotelStructureBuilder setRoomsPerFloor(int rooms);
    /**
     * Adds a new PriceDescriber instance to the set of already added price describers. Check the PriceDescriber interface for further information 
     * @param price the new PriceDescriber to be added
     * @return function pattern - this function returns the object itself
     */
    HotelStructureBuilder addPriceDescriber(PriceDescriber price);
    /**
     * Finalizes the HotelStructure into an instanced object.
     * @return the HotelStructure instance
     */
    HotelStructure build();
}
