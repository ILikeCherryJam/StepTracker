public class Converter {

    int convertToKm(int steps) {
        int km = (75 * steps) / 100000;
        return km;
    }

    int convertStepsToKilocalories(int steps) {
        int kcal = (50 * steps) / 1000;
        return kcal;
    }
}
