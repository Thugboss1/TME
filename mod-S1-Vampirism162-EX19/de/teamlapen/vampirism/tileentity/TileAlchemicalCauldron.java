// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.WorldServer;
import net.minecraft.network.NetworkManager;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntityFurnace;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronCraftingManager;
import de.teamlapen.lib.lib.util.FluidLib;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.util.ISoundReference;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.ITickable;
import de.teamlapen.lib.lib.tile.InventoryTileEntity;

public class TileAlchemicalCauldron extends InventoryTileEntity implements ITickable, ISidedInventory
{
    private static final int SLOT_RESULT = 0;
    private static final int SLOT_LIQUID = 1;
    private static final int SLOT_INGREDIENT = 2;
    private static final int SLOT_FUEL = 3;
    private static final int[] SLOTS_DOWN;
    private static final int[] SLOTS_SIDE;
    private static final int[] SLOTS_TOP;
    private int totalBurnTime;
    private int burnTime;
    private int cookTime;
    private int totalCookTime;
    private boolean cookingClient;
    private boolean burningClient;
    private int liquidColor;
    @SideOnly(Side.CLIENT)
    private ISoundReference boilingSound;
    @Nullable
    private IAlchemicalCauldronRecipe checkedRecipe;
    private String username;
    private UUID ownerID;
    
    private static int getLiquidColor(final ItemStack s) {
        if (s != null && FluidLib.hasFluidItemCap(s)) {
            final IFluidHandler handler = FluidLib.getFluidItemCap(s);
            final FluidStack fluid = handler.drain(10000, false);
            if (fluid != null) {
                return getFluidColor(fluid);
            }
        }
        return AlchemicalCauldronCraftingManager.getInstance().getLiquidColor(s);
    }
    
    private static int getFluidColor(final FluidStack stack) {
        final Fluid fluid = stack.getFluid();
        if (fluid.equals(FluidRegistry.WATER)) {
            return -1070579457;
        }
        if (fluid.equals(FluidRegistry.LAVA)) {
            return -45040;
        }
        int color = fluid.getColor(stack);
        if (color == -1) {
            color = -2;
        }
        return color;
    }
    
    private static boolean isLiquidStack(final ItemStack stack) {
        return getLiquidColor(stack) != -1;
    }
    
    public TileAlchemicalCauldron() {
        super(new InventorySlot[] { new InventorySlot(item -> false, 116, 35), new InventorySlot(TileAlchemicalCauldron::isLiquidStack, 44, 17), new InventorySlot(68, 17), new InventorySlot(TileEntityFurnace::func_145954_b, 56, 53) });
        this.totalBurnTime = 0;
        this.burnTime = 0;
        this.cookTime = 0;
        this.totalCookTime = 0;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return index == 0;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return (direction != EnumFacing.UP || index != 2 || !this.func_94041_b(1, itemStackIn)) && this.func_94041_b(index, itemStackIn);
    }
    
    public boolean canUse(final EntityPlayer player) {
        if (!HunterPlayer.get(player).getSkillHandler().isSkillEnabled(HunterSkills.basic_alchemy)) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.alchemical_cauldron.cannot_use", new Object[] { this.getOwnerName() }));
            return false;
        }
        if (this.isOwner(player)) {
            return true;
        }
        player.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.alchemical_cauldron.other", new Object[] { this.getOwnerName() }));
        return false;
    }
    
    @Nonnull
    @Override
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentTranslation("tile.vampirism.alchemical_cauldron.display", new Object[] { this.getOwnerName(), new TextComponentTranslation("tile.vampirism.alchemical_cauldron.name", new Object[0]) });
    }
    
    @Override
    public int func_174887_a_(final int id) {
        switch (id) {
            case 0: {
                return this.totalBurnTime;
            }
            case 1: {
                return this.burnTime;
            }
            case 2: {
                return this.totalCookTime;
            }
            case 3: {
                return this.cookTime;
            }
            default: {
                return 0;
            }
        }
    }
    
    @Override
    public int func_174890_g() {
        return 4;
    }
    
    @SideOnly(Side.CLIENT)
    public int getLiquidColorClient() {
        return this.liquidColor;
    }
    
    @Nonnull
    public String func_70005_c_() {
        return "vampirism.container.alchemical_cauldron";
    }
    
    public String getOwnerName() {
        if (this.username == null) {
            final EntityPlayer player = this.getOwner();
            if (player == null) {
                return "Unknown";
            }
            this.username = player.getDisplayNameString();
        }
        return this.username;
    }
    
    @Nonnull
    public int[] func_180463_a(final EnumFacing side) {
        switch (side) {
            case UP: {
                return TileAlchemicalCauldron.SLOTS_TOP;
            }
            case DOWN: {
                return TileAlchemicalCauldron.SLOTS_DOWN;
            }
            default: {
                return TileAlchemicalCauldron.SLOTS_SIDE;
            }
        }
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = super.func_189515_b(new NBTTagCompound());
        nbt.func_74757_a("cooking", this.cookTime > 0 && this.isBurning());
        nbt.func_74757_a("burning", this.burnTime > 0);
        nbt.func_74778_a("username", this.getOwnerName());
        final ItemStack liquidItem = this.func_70301_a(1);
        if (liquidItem != null) {
            nbt.func_74782_a("liquidItem", (NBTBase)liquidItem.func_77955_b(new NBTTagCompound()));
        }
        return nbt;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleUpdateTag(@Nonnull final NBTTagCompound nbt) {
        super.handleUpdateTag(nbt);
        this.cookingClient = nbt.func_74767_n("cooking");
        this.burningClient = nbt.func_74767_n("burning");
        if (nbt.func_74764_b("liquidItem")) {
            this.func_70299_a(1, new ItemStack(nbt.func_74775_l("liquidItem")));
        }
        else {
            this.func_70299_a(1, ItemStack.field_190927_a);
        }
        this.username = nbt.func_74779_i("username");
        this.liquidColor = getLiquidColor(this.func_70301_a(1));
        this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
    }
    
    public boolean isBurning() {
        if (this.field_145850_b.field_72995_K) {
            return this.burningClient;
        }
        return this.burnTime > 0;
    }
    
    public boolean isCooking() {
        if (this.field_145850_b.field_72995_K) {
            return this.cookingClient;
        }
        return this.cookTime > 0;
    }
    
    public boolean isFilled() {
        return (!this.field_145850_b.field_72995_K || this.liquidColor != -1) && this.isStackInSlot(1);
    }
    
    public boolean isOwner(final EntityPlayer player) {
        if (this.ownerID != null) {
            return this.ownerID.equals(player.getPersistentID());
        }
        this.setOwner(player);
        return true;
    }
    
    public void markDirty(final boolean sync) {
        super.func_70296_d();
        if (sync) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound tagCompound) {
        super.func_145839_a(tagCompound);
        if (tagCompound.func_74764_b("burntime")) {
            this.burnTime = tagCompound.func_74762_e("burntime");
            this.cookTime = tagCompound.func_74762_e("cooktime");
            this.totalBurnTime = tagCompound.func_74762_e("cooktime_total");
        }
        if (tagCompound.func_186855_b("owner")) {
            this.ownerID = tagCompound.func_186857_a("owner");
        }
        if (tagCompound.func_74764_b("ownername")) {
            this.username = tagCompound.func_74779_i("ownername");
        }
        if (tagCompound.func_74764_b("bypass_recipecheck")) {
            final ItemStack liquid = this.func_70301_a(1);
            final ItemStack ingredient = this.func_70301_a(2);
            if (!liquid.func_190926_b()) {
                this.checkedRecipe = AlchemicalCauldronCraftingManager.getInstance().findRecipe(liquid, ingredient);
            }
        }
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        switch (id) {
            case 0: {
                this.totalBurnTime = value;
                break;
            }
            case 1: {
                this.burnTime = value;
                break;
            }
            case 2: {
                this.totalCookTime = value;
                break;
            }
            case 3: {
                this.cookTime = value;
                break;
            }
        }
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack stack) {
        super.func_70299_a(slot, stack);
        if (slot == 1 && this.field_145850_b instanceof WorldServer) {
            ((WorldServer)this.field_145850_b).func_184164_w().func_180244_a(this.field_174879_c);
        }
    }
    
    public void func_73660_a() {
        final boolean wasBurning = this.isBurning();
        final boolean wasCooking = this.cookTime > 0;
        boolean dirty = false;
        if (wasBurning) {
            --this.burnTime;
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.isBurning() || (this.isStackInSlot(1) && this.isStackInSlot(3))) {
                if (!this.isBurning() && this.canCook()) {
                    this.burnTime = TileEntityFurnace.func_145952_a(this.func_70301_a(3));
                    if (this.isBurning()) {
                        this.func_70298_a(3, 1);
                        dirty = true;
                    }
                    this.totalBurnTime = this.burnTime;
                }
                if (this.isBurning() && this.canCook()) {
                    ++this.cookTime;
                    if (this.cookTime >= this.totalCookTime) {
                        this.cookTime = 0;
                        this.totalCookTime = this.getCookTime();
                        this.finishCooking();
                        dirty = true;
                    }
                }
                else {
                    this.cookTime = 0;
                }
            }
            else if (!this.isBurning() && this.cookTime > 0) {
                this.cookTime = MathHelper.func_76125_a(this.cookTime - 2, 0, this.totalCookTime);
            }
            if (wasBurning != this.isBurning()) {
                dirty = true;
            }
            else if (wasCooking != this.cookTime > 0) {
                dirty = true;
            }
        }
        else if (this.isCooking() && this.boilingSound == null && this.field_145850_b.field_73012_v.nextInt(25) == 0) {
            (this.boilingSound = VampLib.proxy.createSoundReference(ModSounds.boiling, SoundCategory.BLOCKS, this.func_174877_v(), 0.015f, 7.0f)).startPlaying();
        }
        else if (!this.isCooking() && this.boilingSound != null) {
            this.boilingSound.stopPlaying();
            this.boilingSound = null;
        }
        if (dirty) {
            this.markDirty(true);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74768_a("burntime", this.burnTime);
        compound.func_74768_a("cooktime", this.cookTime);
        compound.func_74768_a("cooktime_total", this.totalCookTime);
        if (this.ownerID != null) {
            compound.func_186854_a("owner", this.ownerID);
        }
        if (this.username != null) {
            compound.func_74778_a("ownername", this.username);
        }
        if (this.checkedRecipe != null) {
            compound.func_74757_a("bypass_recipecheck", true);
        }
        return compound;
    }
    
    private boolean canCook() {
        if (!this.isStackInSlot(1)) {
            return false;
        }
        final IAlchemicalCauldronRecipe recipe = AlchemicalCauldronCraftingManager.getInstance().findRecipe(this.func_70301_a(1), this.func_70301_a(2));
        if (recipe == null) {
            return false;
        }
        this.totalCookTime = recipe.getCookingTime();
        if (!this.canPlayerCook(recipe)) {
            return false;
        }
        if (!this.isStackInSlot(0)) {
            return true;
        }
        if (!this.func_70301_a(0).func_77969_a(recipe.getOutput())) {
            return false;
        }
        final int size = this.func_70301_a(0).func_190916_E() + recipe.getOutput().func_190916_E();
        return size <= this.func_70297_j_() && size <= this.func_70301_a(0).func_77976_d();
    }
    
    private boolean canPlayerCook(final IAlchemicalCauldronRecipe recipe) {
        if (this.checkedRecipe != null && this.checkedRecipe.equals(recipe)) {
            return true;
        }
        final EntityPlayer owner = this.getOwner();
        if (owner == null) {
            return false;
        }
        final IHunterPlayer player = HunterPlayer.get(owner);
        final ISkillHandler<IHunterPlayer> handler = player.getSkillHandler();
        final boolean flag = recipe.canBeCooked(player.getLevel(), handler);
        if (flag) {
            this.checkedRecipe = recipe;
            return true;
        }
        this.checkedRecipe = null;
        return false;
    }
    
    private void finishCooking() {
        if (this.canCook()) {
            final IAlchemicalCauldronRecipe recipe = AlchemicalCauldronCraftingManager.getInstance().findRecipe(this.func_70301_a(1), this.func_70301_a(2));
            if (!this.isStackInSlot(0)) {
                this.func_70299_a(0, recipe.getOutput().func_77946_l());
            }
            else if (this.func_70301_a(0).func_77969_a(recipe.getOutput())) {
                this.func_70301_a(0).func_190917_f(recipe.getOutput().func_190916_E());
            }
            if (recipe.isValidLiquidItem(this.func_70301_a(1))) {
                this.func_70298_a(1, 1);
            }
            else {
                final ItemStack fluidContainer = this.func_70301_a(1);
                final FluidStack s = recipe.isValidFluidItem(fluidContainer);
                if (s != null) {
                    final IFluidHandlerItem handler = (IFluidHandlerItem)FluidLib.getFluidItemCap(fluidContainer);
                    handler.drain(s, true);
                    this.func_70299_a(1, handler.getContainer());
                }
                else {
                    VampirismMod.log.w("AlchemicalCauldron", "Cooked item without valid input liquid (Recipe %s, Input %s)", recipe, fluidContainer);
                }
            }
            this.func_70298_a(2, 1);
        }
    }
    
    private int getCookTime() {
        return 200;
    }
    
    @Nullable
    private EntityPlayer getOwner() {
        if (this.ownerID != null && !this.field_145850_b.field_72995_K) {
            return (EntityPlayer)FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(this.ownerID);
        }
        return null;
    }
    
    public void setOwner(final EntityPlayer player) {
        this.ownerID = player.getPersistentID();
        this.markDirty(true);
    }
    
    private boolean isStackInSlot(final int slot) {
        return !this.func_70301_a(slot).func_190926_b();
    }
    
    static {
        SLOTS_DOWN = new int[] { 0 };
        SLOTS_SIDE = new int[] { 3 };
        SLOTS_TOP = new int[] { 2, 1 };
    }
}
