// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import forestry.api.genetics.AlleleManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public abstract class SlotValidator extends Validator<ItemStack>
{
    @Nullable
    private final ValidatorSprite sprite;
    
    public SlotValidator(@Nullable final ValidatorSprite icon) {
        this.sprite = icon;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getIcon(final boolean input) {
        return (this.sprite == null) ? null : this.sprite.getSprite(input).getSprite();
    }
    
    public static class Item extends SlotValidator
    {
        private final ItemStack target;
        
        public Item(final ItemStack target, final ValidatorSprite icon) {
            super(icon);
            this.target = target;
        }
        
        @Override
        public boolean isValid(final ItemStack itemStack) {
            return itemStack.func_77969_a(this.target);
        }
        
        @Override
        public String getTooltip() {
            return this.target.func_82833_r();
        }
    }
    
    public static class Individual extends SlotValidator
    {
        public Individual() {
            super(null);
        }
        
        @Override
        public boolean isValid(final ItemStack itemStack) {
            return AlleleManager.alleleRegistry.getIndividual(itemStack) != null;
        }
        
        @Override
        public String getTooltip() {
            return "Breedable Individual";
        }
    }
}
