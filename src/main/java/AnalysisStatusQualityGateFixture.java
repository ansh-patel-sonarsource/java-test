final class AnalysisStatusQualityGateFixture {
  int nullDereference() {
    String missing = null;
    return missing.length();
  }

  int divideByZero(int numerator) {
    final int denominator = 0;
    return numerator / denominator;
  }
}
