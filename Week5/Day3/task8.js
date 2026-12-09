function numVowels(str) {
    // Loops over every character 
   let count = 0;
   let vowels = "aeiou";
   str = str.toLowerCase();

   for (i = 0; i < str.length; i++) {
        if (vowels.indexOf(str[i]) != -1) {
            count++;
        }
   }
   return count;
}

console.log(`Count of vowels in Hello world: ${numVowels("Hello world")}`);