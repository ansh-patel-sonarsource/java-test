public class AsyncEventsE2E {
  // SC-45950 e2e: trivial file to trigger a PR analysis on Dev4
  public int unusedParam(int a, int b) {
    int unused = 42;
    return a;
  }
}
