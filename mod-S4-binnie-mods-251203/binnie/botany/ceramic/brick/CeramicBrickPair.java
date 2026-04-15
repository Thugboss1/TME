// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.ceramic.brick;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.core.util.I18N;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.block.Block;
import binnie.botany.modules.ModuleCeramic;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import binnie.botany.api.genetics.EnumFlowerColor;

public class CeramicBrickPair
{
    public static final CeramicBrickPair EMPTY;
    private final EnumFlowerColor colorFirst;
    private final EnumFlowerColor colorSecond;
    private CeramicBrickType type;
    private int ordinal;
    
    public CeramicBrickPair(final EnumFlowerColor colorFirst, final EnumFlowerColor colorSecond, final CeramicBrickType type) {
        this.colorFirst = colorFirst;
        this.colorSecond = colorSecond;
        this.type = type;
        this.ordinal = colorFirst.ordinal() + colorSecond.ordinal() * 256 + type.ordinal() * 256 * 256;
    }
    
    public CeramicBrickPair(final ItemStack stack) {
        this(getId(stack));
    }
    
    public CeramicBrickPair(final int id) {
        this.colorFirst = EnumFlowerColor.get(id & 0xFF);
        this.colorSecond = EnumFlowerColor.get(id >> 8 & 0xFF);
        this.type = CeramicBrickType.get(id >> 16 & 0xFF);
    }
    
    public boolean isTwoColors() {
        return this.type.canDouble() && this.colorSecond != this.colorFirst;
    }
    
    public static int getId(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return CeramicBrickPair.EMPTY.ordinal();
        }
        final NBTTagCompound nbtTagCompound = stack.func_77978_p();
        return nbtTagCompound.func_74762_e("id");
    }
    
    public ItemStack getStack(final int i) {
        final ItemStack stack = new ItemStack((Block)ModuleCeramic.ceramicBrick, i);
        stack.func_77983_a("id", (NBTBase)new NBTTagInt(this.ordinal()));
        return stack;
    }
    
    public String getName() {
        String name = this.colorFirst.getFlowerColorAllele().getColorName();
        if (this.type.canDouble() && this.colorSecond != this.colorFirst) {
            name = name + " & " + this.colorSecond.getFlowerColorAllele().getColorName();
        }
        return I18N.localise("botany.ceramic.type." + this.type.getId() + ".name", name);
    }
    
    public int ordinal() {
        return this.ordinal;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite(final int pass) {
        final TextureAtlasSprite[] sprites = this.type.getSprites();
        Preconditions.checkState(sprites != null, (Object)"Sprites have not been registered.");
        return sprites[pass];
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(this.type.ordinal());
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof CeramicBrickPair && ((CeramicBrickPair)obj).type == this.type;
    }
    
    public EnumFlowerColor getColorFirst() {
        return this.colorFirst;
    }
    
    public EnumFlowerColor getColorSecond() {
        return this.colorSecond;
    }
    
    public CeramicBrickType getType() {
        return this.type;
    }
    
    public void setType(final CeramicBrickType type) {
        this.type = type;
    }
    
    static {
        EMPTY = new CeramicBrickPair(EnumFlowerColor.DarkSeaGreen, EnumFlowerColor.DarkSeaGreen, CeramicBrickType.TILE);
    }
}
