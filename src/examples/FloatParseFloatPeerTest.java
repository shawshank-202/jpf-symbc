import org.sosy_lab.sv_benchmarks.Verifier;

public class FloatParseFloatPeerTest {

  public static void main(String[] args) {

    String s = Verifier.nondetString();

    float f = Float.parseFloat(s);

    // ensure execution reaches here without NumberFormatException
    assert true;
  }
}
