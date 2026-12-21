package kadai_021;

public class DictionaryExec_Chapter21 {

	public static void main(String[] args) {
		
		Dictionary_Chapter21 word = new Dictionary_Chapter21();
		
		
		
		String[] englishWord = {"apple", "banana", "grape", "orange"};
		
		for(int i = 0; i < englishWord.length; i++) {
			String mean = word.serchDictionary(englishWord[i]);
			if(mean == null) {
				System.out.println(englishWord[i] + "は辞書に存在しません");
			} else {
				System.out.println(englishWord[i] + "の意味は" + mean);
			}
			
		}

	}

}


