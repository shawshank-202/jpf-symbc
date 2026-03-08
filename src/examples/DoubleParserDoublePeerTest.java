import org.sosy_lab.sv_benchmarks.Verifier;

public class DoubleParserDoublePeerTest {

  public static void main(String[] args) {

    String s = Verifier.nondetString();

    double d = Double.parseDouble(s);

    // If we reach here, the peer prevented NumberFormatException
    assert true;
  }
}