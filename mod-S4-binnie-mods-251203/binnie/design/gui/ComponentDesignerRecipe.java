// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.gui;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import javax.annotation.Nullable;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.ErrorState;
import binnie.design.api.IDesignMaterial;
import net.minecraft.item.ItemStack;
import binnie.design.Design;
import net.minecraft.nbt.NBTTagCompound;
import binnie.design.EnumDesign;
import binnie.core.machines.Machine;
import binnie.design.api.IDesign;
import binnie.design.api.IDesignerType;
import binnie.core.machines.errors.IErrorStateSource;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.component.IComponentRecipe;
import binnie.core.machines.component.ComponentRecipe;

public class ComponentDesignerRecipe extends ComponentRecipe implements IComponentRecipe, INetwork.GuiNBT, IErrorStateSource
{
    private final IDesignerType type;
    private IDesign design;
    
    public ComponentDesignerRecipe(final Machine machine, final IDesignerType type) {
        super(machine);
        this.design = EnumDesign.Diamond;
        this.type = type;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        super.readFromNBT(nbttagcompound);
        this.setDesign(Design.getDesignManager().getDesign(nbttagcompound.func_74762_e("design")));
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound1) {
        final NBTTagCompound nbttagcompound2 = super.writeToNBT(nbttagcompound1);
        nbttagcompound2.func_74768_a("design", Design.getDesignManager().getDesignIndex(this.design));
        return nbttagcompound2;
    }
    
    @Override
    public boolean isRecipe() {
        return !this.getProduct().func_190926_b();
    }
    
    @Override
    public ItemStack getProduct() {
        final ItemStack plank1 = this.getUtil().getStack(1);
        final ItemStack plank2 = this.getUtil().getStack(2);
        if (plank1.func_190926_b() || plank2.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final IDesignMaterial type1 = this.type.getSystem().getMaterial(plank1);
        final IDesignMaterial type2 = this.type.getSystem().getMaterial(plank2);
        final IDesign design = this.getDesign();
        return this.type.getBlock(type1, type2, design);
    }
    
    @Override
    public ItemStack doRecipe(final boolean takeItem) {
        if (!this.isRecipe()) {
            return ItemStack.field_190927_a;
        }
        if (this.canWork() != null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack product = this.getProduct();
        if (takeItem) {
            final ItemStack a = this.getUtil().decreaseStack(1, 1);
            if (a.func_190926_b()) {
                this.getUtil().decreaseStack(2, 1);
            }
            else if (this.design != EnumDesign.Blank) {
                this.getUtil().decreaseStack(2, 1);
            }
            this.getUtil().decreaseStack(0, 1);
        }
        return product;
    }
    
    public IDesign getDesign() {
        return this.design;
    }
    
    private void setDesign(final IDesign design) {
        this.design = design;
    }
    
    @Nullable
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(0)) {
            return new ErrorState(DesignErrorCode.DESIGNER_NO_ADHESIVE, 0);
        }
        return null;
    }
    
    @Nullable
    @Override
    public ErrorState canProgress() {
        return null;
    }
    
    @Override
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74777_a("d", (short)Design.getDesignManager().getDesignIndex(this.getDesign()));
        data.put("design", tag);
    }
    
    @Override
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("design")) {
            this.setDesign(Design.getDesignManager().getDesign(nbt.func_74765_d("d")));
        }
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("recipe")) {
            final InventoryPlayer playerInv = player.field_71071_by;
            final ItemStack recipe = this.doRecipe(false);
            if (!recipe.func_190926_b()) {
                if (playerInv.func_70445_o().func_190926_b()) {
                    playerInv.func_70437_b(this.doRecipe(true));
                }
                else if (playerInv.func_70445_o().func_77969_a(recipe) && ItemStack.func_77970_a(playerInv.func_70445_o(), recipe)) {
                    final int fit = recipe.func_77976_d() - (recipe.func_190916_E() + playerInv.func_70445_o().func_190916_E());
                    if (fit >= 0) {
                        this.doRecipe(true);
                        recipe.func_190917_f(playerInv.func_70445_o().func_190916_E());
                        playerInv.func_70437_b(recipe);
                    }
                }
                player.field_71070_bA.func_75142_b();
                if (player instanceof EntityPlayerMP) {
                    ((EntityPlayerMP)player).func_71113_k();
                }
            }
        }
        else if (name.equals("design")) {
            this.setDesign(Design.getDesignManager().getDesign(nbt.func_74762_e("d")));
        }
    }
    
    public IDesignerType getDesignerType() {
        return this.type;
    }
}
