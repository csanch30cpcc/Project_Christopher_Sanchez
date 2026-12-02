import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Demo
{
    public static void main(String[] args)
    {
        ArrayList<Policy> policies = new ArrayList<Policy>();
        int smokerCount = 0;
        int nonSmokerCount = 0;

        try
        {
            Scanner inputFile = new Scanner(new File("PolicyInformation.txt"));

            while (inputFile.hasNextLine())
            {
                String policyNumberLine = inputFile.nextLine().trim();

                // Skip blank lines between records.
                if (policyNumberLine.length() == 0)
                {
                    continue;
                }

                int policyNumber = Integer.parseInt(policyNumberLine);
                String providerName = inputFile.nextLine().trim();
                String firstName = inputFile.nextLine().trim();
                String lastName = inputFile.nextLine().trim();
                int age = Integer.parseInt(inputFile.nextLine().trim());
                String smokingStatus = inputFile.nextLine().trim();
                double height = Double.parseDouble(inputFile.nextLine().trim());
                double weight = Double.parseDouble(inputFile.nextLine().trim());

                PolicyHolder holder = new PolicyHolder(firstName, lastName, age,
                        smokingStatus, height, weight);

                Policy policy = new Policy(policyNumber, providerName, holder);
                policies.add(policy);
            }

            inputFile.close();

            for (Policy policy : policies)
            {
                // Passing the object to println implicitly calls toString().
                System.out.println();
                System.out.println(policy);
                System.out.println();

                if (policy.getPolicyHolder().getSmokingStatus()
                        .equalsIgnoreCase("smoker"))
                {
                    smokerCount++;
                }
                else if (policy.getPolicyHolder().getSmokingStatus()
                        .equalsIgnoreCase("non-smoker"))
                {
                    nonSmokerCount++;
                }
            }

            System.out.println("The number of Policy objects created is: "
                    + Policy.getPolicyCount());
            System.out.println("The number of policies with a smoker is: "
                    + smokerCount);
            System.out.println("The number of policies with a non-smoker is: "
                    + nonSmokerCount);
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: PolicyInformation.txt could not be found.");
            System.out.println("Place the file in the same folder as the Java source files.");
        }
        catch (NumberFormatException e)
        {
            System.out.println("Error: The policy information file contains an invalid number.");
        }
        catch (java.util.NoSuchElementException e)
        {
            System.out.println("Error: A policy record in PolicyInformation.txt is incomplete.");
        }
    }
}
