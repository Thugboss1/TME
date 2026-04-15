// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.ceramic.brick;

import java.util.Iterator;
import binnie.core.block.TileEntityMetadata;
import binnie.botany.items.CeramicItems;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleCeramic;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.IStringSerializable;

public enum CeramicBrickType implements IStringSerializable
{
    TILE("tile") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            if (stacks.size() != 4) {
                return ItemStack.field_190927_a;
            }
            int mortars = 0;
            int blocks = 0;
            int blockColor = -1;
            for (final ItemStack stack : stacks) {
                if (this.isMortar(stack)) {
                    ++mortars;
                }
                else {
                    if (stack.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramic)) {
                        return ItemStack.field_190927_a;
                    }
                    ++blocks;
                    final int color = TileEntityMetadata.getItemDamage(stack);
                    if (blockColor == -1) {
                        blockColor = color;
                    }
                    else {
                        if (blockColor != color) {
                            return ItemStack.field_190927_a;
                        }
                        continue;
                    }
                }
            }
            if (mortars != 1) {
                return ItemStack.field_190927_a;
            }
            final EnumFlowerColor c = EnumFlowerColor.get(blockColor);
            return new CeramicBrickPair(c, c, CeramicBrickType.TILE).getStack(3);
        }
    }, 
    BRICK("brick") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            return this.getBrickRecipe(this, stacks);
        }
    }, 
    STRIPE_BRICK("brickstripe") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            return this.getBrickRecipe(this, stacks);
        }
    }, 
    LARGE_BRICK("bricklarge") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            if (stacks.size() == 1) {
                final ItemStack stack3 = stacks.get(0);
                final CeramicBrickPair type3 = new CeramicBrickPair(stack3);
                if (type3.getType() == CeramicBrickType.VERTICAL_LARGE_BRICK) {
                    type3.setType(this);
                    return type3.getStack(1);
                }
                return ItemStack.field_190927_a;
            }
            else {
                if (stacks.size() != 3) {
                    return ItemStack.field_190927_a;
                }
                final int[] colors = { -1, -1 };
                int a = 0;
                int b = 0;
                for (final ItemStack stack4 : stacks) {
                    if (stack4.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramicBrick)) {
                        return ItemStack.field_190927_a;
                    }
                    final CeramicBrickPair type4 = new CeramicBrickPair(stack4);
                    if (type4.getType() != CeramicBrickType.TILE) {
                        return ItemStack.field_190927_a;
                    }
                    final int color5 = type4.getColorFirst().ordinal();
                    if (colors[0] == -1) {
                        colors[0] = color5;
                        ++a;
                    }
                    else if (colors[0] == color5) {
                        ++a;
                    }
                    else if (colors[1] == -1) {
                        colors[1] = color5;
                        ++b;
                    }
                    else {
                        if (colors[1] != color5) {
                            return ItemStack.field_190927_a;
                        }
                        ++b;
                    }
                }
                if (colors[1] == -1) {
                    colors[1] = colors[0];
                }
                return new CeramicBrickPair(EnumFlowerColor.get(colors[0]), EnumFlowerColor.get(colors[1]), CeramicBrickType.LARGE_BRICK).getStack(3);
            }
        }
    }, 
    SPLIT("split") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            if (stacks.size() != 4) {
                return ItemStack.field_190927_a;
            }
            final int[] colors = { -1, -1 };
            int altCounter = 0;
            for (final ItemStack stack2 : stacks) {
                final int alt = (altCounter != 0 && altCounter != 3) ? 1 : 0;
                if (stack2.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramicBrick)) {
                    return ItemStack.field_190927_a;
                }
                final CeramicBrickPair type = new CeramicBrickPair(stack2);
                if (type.getType() != CeramicBrickType.TILE) {
                    return ItemStack.field_190927_a;
                }
                final int color2 = type.getColorFirst().ordinal();
                if (colors[alt] == -1) {
                    colors[alt] = color2;
                }
                else if (colors[alt] != color2) {
                    return ItemStack.field_190927_a;
                }
                ++altCounter;
            }
            return new CeramicBrickPair(EnumFlowerColor.get(colors[0]), EnumFlowerColor.get(colors[1]), CeramicBrickType.SPLIT).getStack(4);
        }
    }, 
    CHEQUERED("cheque") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            if (stacks.size() != 4) {
                return ItemStack.field_190927_a;
            }
            final int[] colors = { -1, -1 };
            for (final ItemStack stack2 : stacks) {
                if (stack2.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramicBrick)) {
                    return ItemStack.field_190927_a;
                }
                final CeramicBrickPair type2 = new CeramicBrickPair(stack2);
                if (type2.getType() != CeramicBrickType.SPLIT) {
                    return ItemStack.field_190927_a;
                }
                final int color3 = type2.getColorFirst().ordinal();
                final int color4 = type2.getColorSecond().ordinal();
                if (colors[0] == -1) {
                    colors[0] = color3;
                    colors[1] = color4;
                }
                else {
                    if (colors[0] != color3 || colors[1] != color4) {
                        return ItemStack.field_190927_a;
                    }
                    continue;
                }
            }
            return new CeramicBrickPair(EnumFlowerColor.get(colors[0]), EnumFlowerColor.get(colors[1]), CeramicBrickType.CHEQUERED).getStack(4);
        }
    }, 
    MIXED("mixed") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            if (stacks.size() != 4) {
                return ItemStack.field_190927_a;
            }
            final int[] colors = { -1, -1 };
            for (final ItemStack stack2 : stacks) {
                if (stack2.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramicBrick)) {
                    return ItemStack.field_190927_a;
                }
                final CeramicBrickPair type2 = new CeramicBrickPair(stack2);
                if (type2.isTwoColors()) {
                    return ItemStack.field_190927_a;
                }
                final int color3 = type2.getColorFirst().ordinal();
                if (type2.getType() == CeramicBrickType.SPLIT) {
                    if (colors[1] != -1) {
                        return ItemStack.field_190927_a;
                    }
                    colors[1] = color3;
                }
                else {
                    if (type2.getType() != CeramicBrickType.CHEQUERED) {
                        return ItemStack.field_190927_a;
                    }
                    if (colors[0] == -1) {
                        colors[0] = color3;
                    }
                    else if (colors[0] != color3) {
                        return ItemStack.field_190927_a;
                    }
                }
                type2.getColorSecond().ordinal();
            }
            if (colors[0] == -1 || colors[1] == -1) {
                return ItemStack.field_190927_a;
            }
            return new CeramicBrickPair(EnumFlowerColor.get(colors[0]), EnumFlowerColor.get(colors[1]), CeramicBrickType.MIXED).getStack(4);
        }
    }, 
    VERTICAL_BRICK("verticalbrick") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            return this.getVerticalBrickRecipe(stacks);
        }
    }, 
    VERTICAL_STRIPE_BRICK("verticalbrickstripe") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            return this.getVerticalBrickRecipe(stacks);
        }
    }, 
    VERTICAL_LARGE_BRICK("verticalbricklarge") {
        @Override
        public ItemStack getRecipe(final List<ItemStack> stacks) {
            return this.getVerticalBrickRecipe(stacks);
        }
    };
    
    public static final CeramicBrickType[] VALUES;
    private final String id;
    @SideOnly(Side.CLIENT)
    @Nullable
    private TextureAtlasSprite[] sprites;
    
    private CeramicBrickType(final String id) {
        this.id = id;
    }
    
    public static CeramicBrickType get(final int id) {
        return CeramicBrickType.VALUES[id % CeramicBrickType.VALUES.length];
    }
    
    public boolean canDouble() {
        return this != CeramicBrickType.TILE;
    }
    
    public abstract ItemStack getRecipe(final List<ItemStack> p0);
    
    protected ItemStack getVerticalBrickRecipe(final List<ItemStack> stacks) {
        if (stacks.size() != 1) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack5 = stacks.get(0);
        final CeramicBrickPair type = new CeramicBrickPair(stack5);
        if (type.getType() == CeramicBrickType.LARGE_BRICK) {
            type.setType(CeramicBrickType.VERTICAL_LARGE_BRICK);
            return type.getStack(1);
        }
        if (type.getType() == CeramicBrickType.BRICK) {
            type.setType(CeramicBrickType.VERTICAL_BRICK);
            return type.getStack(1);
        }
        if (type.getType() == CeramicBrickType.STRIPE_BRICK) {
            type.setType(CeramicBrickType.VERTICAL_STRIPE_BRICK);
            return type.getStack(1);
        }
        return ItemStack.field_190927_a;
    }
    
    protected ItemStack getBrickRecipe(final CeramicBrickType ceramicType, final List<ItemStack> stacks) {
        if (stacks.size() == 1) {
            final ItemStack stack5 = stacks.get(0);
            final CeramicBrickPair type = new CeramicBrickPair(stack5);
            if (type.getType() == CeramicBrickType.VERTICAL_BRICK) {
                type.setType(ceramicType);
                return type.getStack(1);
            }
            if (type.getType() == CeramicBrickType.STRIPE_BRICK) {
                type.setType(ceramicType);
                return type.getStack(1);
            }
            return ItemStack.field_190927_a;
        }
        else {
            if (stacks.size() == 4) {
                final int[] colors = { -1, -1 };
                for (int index2 = 0; index2 < stacks.size(); ++index2) {
                    final ItemStack stack6 = stacks.get(index2);
                    if (stack6.func_77973_b() != Item.func_150898_a((Block)ModuleCeramic.ceramicBrick)) {
                        return ItemStack.field_190927_a;
                    }
                    final CeramicBrickPair type2 = new CeramicBrickPair(stack6);
                    if (type2.getType() != CeramicBrickType.LARGE_BRICK) {
                        return ItemStack.field_190927_a;
                    }
                    final int color5 = type2.getColorFirst().ordinal();
                    final int color6 = type2.getColorSecond().ordinal();
                    int alt2 = (index2 != 0 && index2 != 3) ? 1 : 0;
                    if (ceramicType == CeramicBrickType.STRIPE_BRICK) {
                        alt2 = 0;
                    }
                    if (colors[alt2] == -1) {
                        colors[alt2] = color5;
                        colors[1 - alt2] = color6;
                    }
                    else if (colors[alt2] != color5 || colors[1 - alt2] != color6) {
                        return ItemStack.field_190927_a;
                    }
                }
                return new CeramicBrickPair(EnumFlowerColor.get(colors[0]), EnumFlowerColor.get(colors[1]), ceramicType).getStack(4);
            }
            return ItemStack.field_190927_a;
        }
    }
    
    protected boolean isMortar(final ItemStack stack) {
        return stack.func_77973_b() == ModuleCeramic.misc && stack.func_77952_i() == CeramicItems.MORTAR.ordinal();
    }
    
    public String func_176610_l() {
        return this.id;
    }
    
    public String getId() {
        return this.id;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite[] getSprites() {
        return this.sprites;
    }
    
    @SideOnly(Side.CLIENT)
    public void setSprites(final TextureAtlasSprite[] sprites) {
        this.sprites = sprites;
    }
    
    static {
        VALUES = values();
    }
}
