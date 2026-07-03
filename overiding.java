class RBI {

    double rateOfInterest() {
        return 6.5;
    }

}

class SBI extends RBI {

    @Override
    double rateOfInterest() {
        return 7.2;
    }

    

}