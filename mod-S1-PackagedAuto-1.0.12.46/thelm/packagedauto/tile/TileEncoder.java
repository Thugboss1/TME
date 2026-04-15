// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.tile;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thelm.packagedauto.client.gui.GuiEncoder;
import thelm.packagedauto.container.ContainerEncoder;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import thelm.packagedauto.recipe.RecipeTypeProcessing;
import thelm.packagedauto.api.IRecipeList;
import java.util.List;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IRecipeInfo;
import java.util.ArrayList;
import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.text.translation.I18n;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packagedauto.inventory.InventoryEncoder;
import thelm.packagedauto.inventory.InventoryEncoderPattern;

public class TileEncoder extends TileBase
{
    public static int patternSlots;
    public final InventoryEncoderPattern[] patternInventories;
    public int patternIndex;
    
    public TileEncoder() {
        this.patternInventories = new InventoryEncoderPattern[TileEncoder.patternSlots];
        this.setInventory(new InventoryEncoder(this));
        for (int i = 0; i < this.patternInventories.length; ++i) {
            this.patternInventories[i] = new InventoryEncoderPattern(this);
        }
    }
    
    @Override
    protected String getLocalizedName() {
        return I18n.func_74838_a("tile.packagedauto.encoder.name");
    }
    
    public void func_145834_a(final World world) {
        super.func_145834_a(world);
        for (final InventoryEncoderPattern inv : this.patternInventories) {
            inv.updateRecipeInfo(false);
        }
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound nbt) {
        super.readSyncNBT(nbt);
        this.patternIndex = nbt.func_74771_c("PatternIndex");
        for (int i = 0; i < this.patternInventories.length; ++i) {
            this.patternInventories[i].readFromNBT(nbt.func_74775_l(String.format("Pattern%02d", i)));
        }
    }
    
    @Override
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbt) {
        super.writeSyncNBT(nbt);
        nbt.func_74774_a("PatternIndex", (byte)this.patternIndex);
        for (int i = 0; i < this.patternInventories.length; ++i) {
            final NBTTagCompound subNBT = new NBTTagCompound();
            this.patternInventories[i].writeToNBT(subNBT);
            nbt.func_74782_a(String.format("Pattern%02d", i), (NBTBase)subNBT);
        }
        return nbt;
    }
    
    public void setPatternIndex(final int patternIndex) {
        this.patternIndex = patternIndex;
        this.syncTile(false);
        this.func_70296_d();
    }
    
    public void saveRecipeList(final boolean single) {
        final ItemStack stack = this.inventory.func_70301_a(0);
        if (stack.func_77973_b() instanceof IRecipeListItem) {
            final List<IRecipeInfo> recipeList = new ArrayList<IRecipeInfo>();
            if (!single) {
                for (final InventoryEncoderPattern inv : this.patternInventories) {
                    if (inv.recipeInfo != null) {
                        recipeList.add(inv.recipeInfo);
                    }
                }
            }
            else {
                final InventoryEncoderPattern inv2 = this.patternInventories[this.patternIndex];
                if (inv2.recipeInfo != null) {
                    recipeList.add(inv2.recipeInfo);
                }
            }
            final IRecipeList recipeListItem = ((IRecipeListItem)stack.func_77973_b()).getRecipeList(stack);
            recipeListItem.setRecipeList(recipeList);
            final NBTTagCompound nbt = recipeListItem.writeToNBT(new NBTTagCompound());
            this.inventory.func_70301_a(0).func_77982_d(nbt);
        }
    }
    
    public void loadRecipeList() {
        final ItemStack stack = this.inventory.func_70301_a(0);
        if (stack.func_77973_b() instanceof IRecipeListItem) {
            final IRecipeList recipeListItem = ((IRecipeListItem)stack.func_77973_b()).getRecipeList(stack);
            final List<IRecipeInfo> recipeList = recipeListItem.getRecipeList();
            for (int i = 0; i < this.patternInventories.length; ++i) {
                final InventoryEncoderPattern inv = this.patternInventories[i];
                if (i < recipeList.size()) {
                    final IRecipeInfo recipe = recipeList.get(i);
                    inv.recipeType = recipe.getRecipeType();
                    inv.setRecipe(recipe.getEncoderStacks());
                }
                else {
                    inv.recipeType = RecipeTypeProcessing.INSTANCE;
                    inv.setRecipe(null);
                }
            }
        }
        else {
            for (final InventoryEncoderPattern inv : this.patternInventories) {
                inv.recipeType = RecipeTypeProcessing.INSTANCE;
                inv.setRecipe(null);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getClientGuiElement(final EntityPlayer player, final Object... args) {
        return new GuiEncoder(new ContainerEncoder(player.field_71071_by, this));
    }
    
    public Container getServerGuiElement(final EntityPlayer player, final Object... args) {
        return new ContainerEncoder(player.field_71071_by, this);
    }
    
    static {
        TileEncoder.patternSlots = 20;
    }
}
