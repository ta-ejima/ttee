//Histtory
// 6/13 Github edit
// 6/26 class名変更
import java.util.ArrayList;
import java.util.List;

class HelloWorld {
   static List<String> LIST_CITY = new ArrayList<String>();      // add 6/13 Github
   // メインメソッド（プログラムのエントリーポイント）
   public static void main(String[] args) {
       // コンソールに文字列を出力
       System.out.println("こんにちは、世界！");

       //// ユーザー一覧を作成する
       List<String> ddd = new ArrayList<String>();
       ddd.add("田中");
       ddd.add("鈴木");
       ddd.add("遠藤");
       addCityList("");
       System.out.println(ddd);
   }
   private static void addCityList(String city){ // add 6/13 Github
        LIST_CITY.add(city);
   }
   @Override
   public String toString() {
    System.out.println("こんにちは、toStringだよ！");
    return super.toString();
   }
}
