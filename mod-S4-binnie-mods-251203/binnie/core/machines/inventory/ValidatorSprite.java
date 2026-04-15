// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import binnie.core.Binnie;
import java.util.ArrayList;
import binnie.core.AbstractMod;
import binnie.core.resource.BinnieSprite;
import java.util.List;

public class ValidatorSprite
{
    private final List<BinnieSprite> spritesInput;
    private final List<BinnieSprite> spritesOutput;
    
    public ValidatorSprite(final AbstractMod mod, final String pathInput, final String pathOutput) {
        this(mod.getModId(), pathInput, pathOutput);
    }
    
    public ValidatorSprite(final String modId, final String pathInput, final String pathOutput) {
        this.spritesInput = new ArrayList<BinnieSprite>();
        this.spritesOutput = new ArrayList<BinnieSprite>();
        this.spritesInput.add(Binnie.RESOURCE.getItemSprite(modId, pathInput));
        this.spritesOutput.add(Binnie.RESOURCE.getItemSprite(modId, pathOutput));
    }
    
    public BinnieSprite getSprite(final boolean input) {
        return input ? this.spritesInput.get(0) : this.spritesOutput.get(0);
    }
}
