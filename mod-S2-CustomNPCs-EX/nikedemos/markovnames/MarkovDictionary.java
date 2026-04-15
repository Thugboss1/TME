// 
// Decompiled by Procyon v0.6.0
// 

package nikedemos.markovnames;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.Map;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.io.InputStream;
import net.minecraft.util.ResourceLocation;
import java.util.Random;

public class MarkovDictionary
{
    private Random rng;
    private int sequenceLen;
    private HashMap2D<String, String, Integer> occurrences;
    
    public MarkovDictionary(final String dictionary, final int seqlen, final Random rng) {
        this.sequenceLen = 3;
        this.occurrences = new HashMap2D<String, String, Integer>();
        this.rng = rng;
        try {
            this.applyDictionary(dictionary, seqlen);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public MarkovDictionary(final String dictionary, final int seqlen) {
        this(dictionary, seqlen, new Random());
    }
    
    public MarkovDictionary(final String dictionary) {
        this(dictionary, 3, new Random());
    }
    
    public MarkovDictionary(final String dictionary, final Random rng) {
        this(dictionary, 3, rng);
    }
    
    private InputStream getResource(final ResourceLocation resourceLocation) {
        final ModContainer container = Loader.instance().activeModContainer();
        if (container == null) {
            throw new RuntimeException("Failed to find current mod while looking for resource " + resourceLocation);
        }
        final String resourcePath = String.format("/%s/%s/%s", "assets", resourceLocation.func_110624_b(), resourceLocation.func_110623_a());
        InputStream resourceAsStream = null;
        try {
            resourceAsStream = container.getMod().getClass().getResourceAsStream(resourcePath);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        throw new RuntimeException("Could not find resource " + resourceLocation);
    }
    
    public String getCapitalized(final String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        final char[] chars = str.toCharArray();
        chars[0] = Character.toUpperCase(chars[0]);
        return new String(chars);
    }
    
    public static String readFile(final String path) throws IOException {
        final byte[] encoded = Files.readAllBytes(Paths.get(path, new String[0]));
        return new String(encoded, StandardCharsets.UTF_8);
    }
    
    public void incrementSafe(final String str1, final String str2) {
        if (this.occurrences.containsKeys(str1, str2)) {
            final int curr = this.occurrences.get(str1, str2);
            this.occurrences.put(str1, str2, curr + 1);
        }
        else {
            this.occurrences.put(str1, str2, 1);
        }
    }
    
    public String generateWord() {
        int allEntries = 0;
        for (final Map.Entry<String, Map<String, Integer>> pair : this.occurrences.mMap.entrySet()) {
            final String k = pair.getKey();
            if (k.startsWith("_[") && k.endsWith("_")) {
                allEntries += this.occurrences.get(k, "_TOTAL_");
            }
        }
        int randomNumber = this.rng.nextInt(allEntries);
        final Iterator<Map.Entry<String, Map<String, Integer>>> it = this.occurrences.mMap.entrySet().iterator();
        final StringBuilder sequence = new StringBuilder("");
        while (it.hasNext()) {
            final Map.Entry<String, Map<String, Integer>> pair2 = it.next();
            final String j = pair2.getKey();
            if (j.startsWith("_[") && j.endsWith("_")) {
                final int topLevelEntries = this.occurrences.get(j, "_TOTAL_");
                if (randomNumber < topLevelEntries) {
                    sequence.append(j.substring(1, this.sequenceLen + 1));
                    break;
                }
                randomNumber -= topLevelEntries;
            }
        }
        final StringBuilder word = new StringBuilder("");
        word.append((CharSequence)sequence);
        while (sequence.charAt(sequence.length() - 1) != ']') {
            int subSize = 0;
            for (final Map.Entry<String, Integer> entry : this.occurrences.mMap.get(sequence.toString()).entrySet()) {
                subSize += entry.getValue();
            }
            randomNumber = this.rng.nextInt(subSize);
            final Iterator<Map.Entry<String, Integer>> m = this.occurrences.mMap.get(sequence.toString()).entrySet().iterator();
            String chosen = "";
            while (m.hasNext()) {
                final Map.Entry<String, Integer> entry2 = m.next();
                final int occu = this.occurrences.get(sequence.toString(), entry2.getKey());
                if (randomNumber < occu) {
                    chosen = entry2.getKey();
                    break;
                }
                randomNumber -= occu;
            }
            word.append(chosen);
            sequence.delete(0, 1);
            sequence.append(chosen);
        }
        return this.getPost(word.substring(1, word.length() - 1));
    }
    
    public String getPost(final String str) {
        return this.getCapitalized(str);
    }
    
    public void applyDictionary(final String dictionaryFile, final int seqLen) throws IOException {
        final StringBuilder input = new StringBuilder();
        final ResourceLocation resource = new ResourceLocation("customnpcs:markovnames/" + dictionaryFile);
        final BufferedReader readIn = new BufferedReader(new InputStreamReader(this.getResource(resource), "UTF-8"));
        for (String line = readIn.readLine(); line != null; line = readIn.readLine()) {
            input.append(line).append(" ");
        }
        readIn.close();
        if (input.length() == 0) {
            throw new RuntimeException("Resource was empty: + " + resource);
        }
        if (this.sequenceLen != seqLen) {
            this.sequenceLen = seqLen;
            this.occurrences.clear();
        }
        final String input_str = '[' + input.toString().toLowerCase().replaceAll("[\\t\\n\\r\\s]+", "][") + ']';
        for (int maxCursorPos = input_str.length() - 1 - this.sequenceLen, i = 0; i <= maxCursorPos; ++i) {
            final String seqCurr = input_str.substring(i, i + this.sequenceLen);
            final String seqNext = input_str.substring(i + this.sequenceLen, i + this.sequenceLen + 1);
            this.incrementSafe(seqCurr, seqNext);
            final StringBuilder meta = new StringBuilder("_").append(seqCurr).append("_");
            this.incrementSafe(meta.toString(), "_TOTAL_");
        }
    }
}
