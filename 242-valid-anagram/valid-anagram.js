/**
 * @param {string} s
 * @param {string} t
 * @return {boolean}
 */
var isAnagram = function(s, t) {
    if(s.length !== t.length) return false;

    let count = new Array(26).fill(0);

    for(let i = 0; i <t.length;i++){
        count[s.charCodeAt(i) - 97]++;
        count[t.charCodeAt(i) - 97]--;
    }

    for(let val of count){
        if(val !== 0) return false; 
    }

    return true;
    
};