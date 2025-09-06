// Problem Statement: Cab Booking System (Simplified Ola/Uber)

// A city wants a cab booking system with these requirements:

// Users
// A user can book a cab.
// Each user has: name, phoneNumber.

// Cabs
// Each cab has: cabId, driverName, isAvailable.
// A cab can either be available or booked.

// Trips
// When a user books a cab:
// Assign the first available cab.
// Mark cab as not available.

// Record a Trip with:
// userName
// cabId
// pickupLocation
// dropLocation
// fare


// When the trip ends:
// Mark cab as available again.

// Update the trip status to completed.

// System supports:
// Adding new users
// Adding new cabs
// Booking a cab
// Ending a trip
// Showing all ongoing/completed trips

// 👉 Example Usage
// Users:
// 1. Aniket
// 2. Ramesh

// Cabs:
// 1. Cab-101 (Driver: Rajesh, Available)
// 2. Cab-102 (Driver: Suresh, Available)

// Scenario:
// - Aniket books a cab from "Sector 10" to "Airport" → Cab-101 assigned
// - Ramesh books a cab from "Mall" to "Station" → Cab-102 assigned
// - Aniket ends trip → Cab-101 becomes available again

// -----------------------------------------------------------------------------------------------------
// ⚡ Your task:
// 👉 Design the classes (User, Cab, Trip, maybe a CabBookingSystem manager) with proper relationships.
// You decide whether Trip should be an inner class of CabBookingSystem, User, or independent.



public class Program3 {
    
}
