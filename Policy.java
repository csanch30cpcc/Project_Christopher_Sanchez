public class Policy
{
    private int policyNumber;
    private String providerName;
    private PolicyHolder policyHolder;

    private static int policyCount = 0;

    public Policy()
    {
        policyNumber = 0;
        providerName = "";
        policyHolder = new PolicyHolder();
        policyCount++;
    }

    public Policy(int policyNumber, String providerName, PolicyHolder policyHolder)
    {
        this.policyNumber = policyNumber;
        this.providerName = providerName;

        // Store a copy so outside code cannot change this Policy's holder.
        if (policyHolder == null)
        {
            this.policyHolder = new PolicyHolder();
        }
        else
        {
            this.policyHolder = new PolicyHolder(policyHolder);
        }

        policyCount++;
    }

    public void setPolicyNumber(int policyNumber)
    {
        this.policyNumber = policyNumber;
    }

    public int getPolicyNumber()
    {
        return policyNumber;
    }

    public void setProviderName(String providerName)
    {
        this.providerName = providerName;
    }

    public String getProviderName()
    {
        return providerName;
    }

    // Return a copy to protect the Policy's internal PolicyHolder object.
    public PolicyHolder getPolicyHolder()
    {
        return new PolicyHolder(policyHolder);
    }

    public void setPolicyHolder(PolicyHolder policyHolder)
    {
        if (policyHolder == null)
        {
            this.policyHolder = new PolicyHolder();
        }
        else
        {
            this.policyHolder = new PolicyHolder(policyHolder);
        }
    }

    public double calculatePolicyPrice()
    {
        double price = 600.0;

        if (policyHolder.getAge() > 50)
        {
            price += 75.0;
        }

        if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
        {
            price += 100.0;
        }

        if (policyHolder.calculateBMI() > 35.0)
        {
            price += (policyHolder.calculateBMI() - 35.0) * 20.0;
        }

        return price;
    }

    public static int getPolicyCount()
    {
        return policyCount;
    }

    public String toString()
    {
        return "Policy Number: " + policyNumber
                + "\nProvider Name: " + providerName
                + "\n" + policyHolder
                + "\nPolicy Price: $" + String.format("%.2f", calculatePolicyPrice());
    }
}
