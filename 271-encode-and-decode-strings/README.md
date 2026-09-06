<h2><a href="https://neetcode.io/problems/encode-and-decode-strings">Encode and Decode Strings</a></h2> <img src='https://img.shields.io/badge/Difficulty-Medium-orange' alt='Difficulty: Medium' /><hr><p>Design an algorithm to encode a list of strings to a string. The encoded string is then sent over the network and is decoded back to the original list of strings.</p>

<p>Machine 1 (sender) has the function:</p>
<pre><code>String encode(List&lt;String&gt; strs) {
  // ... your code
  return encoded_string;
}</code></pre>
<p>Machine 2 (receiver) has the function:</p>
<pre><code>List&lt;String&gt; decode(String encoded_string) {
  // ... your code
  return decoded_strs;
}</code></pre>
<p>So Machine 1 does:</p>
<pre><code>String encoded_string = encode(strs);</code></pre>
<p>and Machine 2 does:</p>
<pre><code>List&lt;String&gt; decoded_strs = decode(encoded_string);</code></pre>
<p><code>decoded_strs</code> in Machine 2 should be the same as the input <code>strs</code> in Machine 1.</p>
<p>Implement the <code>encode</code> and <code>decode</code> methods.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">strs = ["Hello","World"]</span></p>

<p><strong>Output:</strong> <span class="example-io">["Hello","World"]</span></p>

<p><strong>Explanation:</strong></p>
<pre><code>Solution solution = new Solution();
String encoded_string = solution.encode(strs); // Machine 1 ---encoded_string---> Machine 2
List&lt;String&gt; decoded_strs = solution.decode(encoded_string);</code></pre>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">strs = [""]</span></p>

<p><strong>Output:</strong> <span class="example-io">[""]</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>0 &lt;= strs.length &lt; 100</code></li>
	<li><code>0 &lt;= strs[i].length &lt; 200</code></li>
	<li><code>strs[i]</code> contains any possible characters out of 256 valid ASCII characters.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> Could you write a generalized algorithm to work on any possible set of characters?</p>
