// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.tile;

import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import com.google.common.base.Strings;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.api.impl.recipe.RecipeBloodAltar;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.core.data.SoulTicket;
import arcaratus.bloodarsenal.ConfigHandler;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.orb.IBloodOrb;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import arcaratus.bloodarsenal.block.BlockAltareAenigmatica;
import net.minecraft.util.EnumFacing;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import net.minecraft.inventory.ISidedInventory;

public class TileAltareAenigmatica extends TileInventory implements ISidedInventory, ITickable
{
    public static final int ORB_SLOT = 9;
    private BlockPos altarPos;
    private String linkedOrbOwner;
    
    public TileAltareAenigmatica() {
        super(10, "altare_aenigmatica");
        this.altarPos = BlockPos.field_177992_a;
        this.linkedOrbOwner = "";
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.altarPos = BloodArsenalUtils.getPosFromNBT(tag);
        this.linkedOrbOwner = tag.func_74779_i("ownerUUID");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        BloodArsenalUtils.writePosToNBT(tag, this.altarPos.func_177958_n(), this.altarPos.func_177956_o(), this.altarPos.func_177952_p());
        tag.func_74778_a("ownerUUID", this.linkedOrbOwner);
        return tag;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        final IBlockState state = this.func_145831_w().func_180495_p(this.field_174879_c);
        if (state.func_177230_c() instanceof BlockAltareAenigmatica) {
            final BlockAltareAenigmatica aenigmatica = (BlockAltareAenigmatica)state.func_177230_c();
            if (EnumFacing.values()[aenigmatica.func_176201_c(state)] == side) {
                return new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
            }
        }
        return new int[0];
    }
    
    public boolean func_180462_a(final int index, final ItemStack stack, final EnumFacing direction) {
        return true;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return true;
    }
    
    public void func_73660_a() {
        if (this.altarPos != BlockPos.field_177992_a) {
            final TileEntity tile = this.func_145831_w().func_175625_s(this.altarPos);
            if (tile instanceof IBloodAltar && tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN) instanceof InvWrapper) {
                final IBloodAltar altar = (IBloodAltar)tile;
                final ItemStack orbStack = this.func_70301_a(9);
                final IItemHandler altarInventory = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.DOWN);
                final boolean inThis = this.checkOrb(orbStack);
                final boolean inAltar = this.checkOrb(altarInventory.getStackInSlot(0));
                if (inThis) {
                    this.manageAltar(altarInventory, orbStack, altar);
                }
                else if (inAltar) {
                    this.manageAltar(altarInventory, altarInventory.getStackInSlot(0), altar);
                }
            }
        }
    }
    
    private boolean canInsertIntoAltar(final IItemHandler altarInventory) {
        return altarInventory.getStackInSlot(0).func_190926_b() || this.checkOrb(altarInventory.getStackInSlot(0));
    }
    
    private boolean checkOrb(final ItemStack orbStack) {
        return orbStack.func_77973_b() instanceof IBloodOrb && orbStack.func_77973_b() instanceof IBindable && ((IBindable)orbStack.func_77973_b()).getBinding(orbStack) != null && ((IBindable)orbStack.func_77973_b()).getBinding(orbStack).getOwnerName().equals(this.linkedOrbOwner);
    }
    
    private void manageAltar(final IItemHandler altarInventory, final ItemStack orbStack, final IBloodAltar altar) {
        final IBloodOrb orb = (IBloodOrb)orbStack.func_77973_b();
        final IBindable sameOrb = (IBindable)orb;
        if (sameOrb.getBinding(orbStack) != null) {
            ItemStack stackInSlot = ItemStack.field_190927_a;
            int slot = -1;
            for (int i = 0; i < 9; ++i) {
                if (!this.func_70301_a(i).func_190926_b()) {
                    stackInSlot = this.func_70301_a(i);
                    slot = i;
                    break;
                }
            }
            final int altarEssence = altar.getCurrentBlood();
            if (!stackInSlot.func_190926_b() && slot > -1) {
                final RecipeBloodAltar altarRecipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getBloodAltar(stackInSlot);
                if (altarRecipe != null && altarRecipe.getInput().apply(stackInSlot) && altar.getTier().toInt() >= altarRecipe.getMinimumTier().toInt()) {
                    if (this.checkOrb(altarInventory.getStackInSlot(0))) {
                        final ItemStack copyStack = altarInventory.getStackInSlot(0).func_77946_l();
                        altarInventory.extractItem(0, 1, false);
                        this.func_70299_a(9, copyStack);
                        altarInventory.insertItem(0, stackInSlot.func_77946_l(), false);
                        this.func_70299_a(slot, ItemStack.field_190927_a);
                        NetworkHelper.syphonFromContainer(orbStack, SoulTicket.block(this.field_145850_b, this.field_174879_c, stackInSlot.func_190916_E() * ConfigHandler.values.altareAenigmaticaMoveMultiplier));
                    }
                    else if (altarRecipe.getSyphon() * stackInSlot.func_190916_E() <= altarEssence && NetworkHelper.canSyphonFromContainer(orbStack, stackInSlot.func_190916_E() * ConfigHandler.values.altareAenigmaticaMoveMultiplier)) {
                        altarInventory.insertItem(0, stackInSlot.func_77946_l(), false);
                        this.func_70299_a(slot, ItemStack.field_190927_a);
                        NetworkHelper.syphonFromContainer(orbStack, SoulTicket.block(this.field_145850_b, this.field_174879_c, stackInSlot.func_190916_E() * ConfigHandler.values.altareAenigmaticaMoveMultiplier));
                    }
                }
                else {
                    this.shoveOrbIntoAltar(altarInventory, orbStack);
                }
            }
            else if (altarInventory.getStackInSlot(0).func_190926_b()) {
                this.shoveOrbIntoAltar(altarInventory, orbStack);
            }
        }
    }
    
    private void shoveOrbIntoAltar(final IItemHandler altarInventory, final ItemStack orbStack) {
        final ItemStack copyStack = orbStack.func_77946_l();
        this.func_70299_a(9, ItemStack.field_190927_a);
        altarInventory.insertItem(0, copyStack, false);
    }
    
    public BlockPos getAltarPos() {
        return this.altarPos;
    }
    
    public void setAltarPos(final BlockPos pos) {
        this.altarPos = pos;
    }
    
    public boolean setLinkedOrbOwner(final EntityPlayer player) {
        final Binding binding = ((IBindable)player.func_184614_ca().func_77973_b()).getBinding(player.func_184614_ca());
        final String probablyOwnerName = (binding == null) ? "" : binding.getOwnerName();
        if (Strings.isNullOrEmpty(probablyOwnerName)) {
            player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localize("chat.bloodarsenal.no_owner", new Object[0])), true);
            return false;
        }
        if (this.linkedOrbOwner.equals(probablyOwnerName)) {
            player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localize("chat.bloodarsenal.already_owner", new Object[0])), true);
            return false;
        }
        this.linkedOrbOwner = probablyOwnerName;
        player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localize("chat.bloodarsenal.set_owner", new Object[] { player.func_70005_c_() })), true);
        return true;
    }
}
