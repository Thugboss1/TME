// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import javax.annotation.Nullable;
import forestry.api.arboriculture.ITreeGenome;
import java.util.Locale;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.ITreekeepingMode;

public class TreekeepingMode implements ITreekeepingMode
{
    public static final ITreekeepingMode easy;
    public static final ITreekeepingMode normal;
    public static final ITreekeepingMode hard;
    public static final ITreekeepingMode hardcore;
    public static final ITreekeepingMode insane;
    private final String name;
    private final float yieldModifier;
    private final float sappinessModifier;
    private final float maturationModifier;
    private final float mutationModifier;
    
    public TreekeepingMode(final String name, final float yieldModifier, final float sappinessModifier, final float maturationModifier, final float mutationModifier) {
        this.name = name;
        this.yieldModifier = yieldModifier;
        this.sappinessModifier = sappinessModifier;
        this.maturationModifier = maturationModifier;
        this.mutationModifier = mutationModifier;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> ret = new ArrayList<String>();
        ret.add("treemode." + this.name.toLowerCase(Locale.ENGLISH) + ".desc");
        return ret;
    }
    
    @Override
    public float getHeightModifier(final ITreeGenome genome, final float currentModifier) {
        return 1.0f;
    }
    
    @Override
    public float getYieldModifier(@Nullable final ITreeGenome genome, final float currentModifier) {
        return this.yieldModifier;
    }
    
    @Override
    public float getSappinessModifier(final ITreeGenome genome, final float currentModifier) {
        return this.sappinessModifier;
    }
    
    @Override
    public float getMaturationModifier(final ITreeGenome genome, final float currentModifier) {
        return this.maturationModifier;
    }
    
    @Override
    public float getMutationModifier(final ITreeGenome genome, final ITreeGenome mate, final float currentModifier) {
        return this.mutationModifier;
    }
    
    static {
        easy = new TreekeepingMode("EASY", 1.4f, 1.3f, 1.2f, 1.2f);
        normal = new TreekeepingMode("NORMAL", 1.0f, 1.0f, 1.0f, 1.0f);
        hard = new TreekeepingMode("HARD", 0.9f, 0.9f, 0.9f, 0.9f);
        hardcore = new TreekeepingMode("HARDCORE", 0.7f, 0.7f, 0.5f, 0.5f);
        insane = new TreekeepingMode("INSANE", 0.5f, 0.5f, 0.2f, 0.1f);
    }
}
