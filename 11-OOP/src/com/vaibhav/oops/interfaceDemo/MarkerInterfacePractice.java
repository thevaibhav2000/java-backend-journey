package com.vaibhav.oops.interfaceDemo;

interface BonusEligible{

}

class PermanentEmployee implements BonusEligible{

}
class ContractEmployee implements BonusEligible{

}

class Intern {

}

class BonusService {

    void checkEligibility(Object employee){

        if (employee instanceof BonusEligible) {
            System.out.println("Eligible for bonus");
        } else {
            System.out.println("Not eligible for bonus");
        }
    }
}
public class MarkerInterfacePractice {

    public static void main(String[] args) {
        BonusService b1 = new BonusService();
        b1.checkEligibility(new PermanentEmployee());
        b1.checkEligibility(new ContractEmployee());
        b1.checkEligibility(new Intern());



    }
}
