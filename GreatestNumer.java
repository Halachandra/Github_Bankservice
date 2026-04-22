public class GreatestNumber{
  public int findGreatest(int a,int b){
    return (a>b) ? a : b;
  }
}
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class greatestNumberTest{
  @Test
  void testGreatest(){
    Greatest obj =new GreatestNumber();
    assertEquals(10, obj.findGreatest(10,5));
  }
}
