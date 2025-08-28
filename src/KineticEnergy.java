/****************************************************************
 * Kinetic Energy                                               *
 * This program calculates a moving object’s kinetic energy.    *
 ****************************************************************/

import java.util.Scanner;    // For the Scanner class

public class KineticEnergy
{
    public static void main(String[] args)
    {
        //*******************************************************
        // Variable declarations                                *
        //*******************************************************
        double objectMass;          // To hold object's Mass in kilograms
        double objectVelocity;      // To hold object's Velocity in meters per second
        double objectKineticEnergy; // To hold object's resulting Kinetic energy in joules

        //*******************************************************
        // Create Scanner object for keyboard input             *
        //*******************************************************
        Scanner keyboard = new Scanner(System.in);

        //*******************************************************
        // Get and validate object mass from user               *
        //*******************************************************
        System.out.print("Enter the object's mass (in kilograms): ");
        objectMass = keyboard.nextDouble();

        while (objectMass <= 0)
        {
            System.out.print("Mass must be greater than 0. Please enter again: ");
            objectMass = keyboard.nextDouble();
        }

        //*******************************************************
        // Get and validate object velocity from user           *
        //*******************************************************
        System.out.print("Enter the object's velocity (in meters per second): ");
        objectVelocity = keyboard.nextDouble();

        while (objectVelocity < 0)
        {
            System.out.print("Velocity cannot be negative. Please enter again: ");
            objectVelocity = keyboard.nextDouble();
        }

        //*******************************************************
        // Call method to calculate kinetic energy              *
        //*******************************************************
        objectKineticEnergy = kineticEnergy(objectMass, objectVelocity);

        //*******************************************************
        // Display result                                       *
        //*******************************************************
        System.out.println();
        System.out.println("The object's kinetic energy is: " + objectKineticEnergy + " joules.");

        //*******************************************************
        // Developer credit                                     *
        //*******************************************************
        System.out.println();
        System.out.println("Developed by: Nikita Baiborodov");
    }

    /************************************************************
     * kineticEnergy method                                     *
     * Calculates and returns kinetic energy using the formula: *
     * KE = 0.5 * m * v^2                                       *
     ************************************************************/
    public static double kineticEnergy(double mass, double velocity)
    {
        return (0.5 * mass * velocity * velocity);
    }
}

