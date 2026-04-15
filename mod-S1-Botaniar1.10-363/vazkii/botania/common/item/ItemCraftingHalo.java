// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.init.Blocks;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.client.gui.crafting.ContainerCraftingHalo;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.common.Botania;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ItemCraftingHalo extends ItemMod
{
    private static final ResourceLocation glowTexture;
    private static final ItemStack craftingTable;
    public static final int SEGMENTS = 12;
    private static final String TAG_LAST_CRAFTING = "lastCrafting";
    private static final String TAG_STORED_RECIPE_PREFIX = "storedRecipe";
    private static final String TAG_ITEM_PREFIX = "item";
    private static final String TAG_EQUIPPED = "equipped";
    private static final String TAG_ROTATION_BASE = "rotationBase";
    
    public ItemCraftingHalo() {
        this("craftingHalo");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public ItemCraftingHalo(final String name) {
        super(name);
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int segment = getSegmentLookedAt(stack, (EntityLivingBase)player);
        final ItemStack itemForPos = getItemForSlot(stack, segment);
        if (segment == 0) {
            player.openGui((Object)Botania.instance, 1, world, (int)((hand == EnumHand.OFF_HAND) ? 1 : 0), 0, 0);
        }
        else if (itemForPos.func_190926_b()) {
            assignRecipe(stack, itemForPos, segment);
        }
        else {
            this.tryCraft(player, stack, segment, true, getFakeInv(player), true);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static IItemHandler getFakeInv(final EntityPlayer player) {
        final ItemStackHandler ret = new ItemStackHandler(player.field_71071_by.field_70462_a.size());
        for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
            ret.setStackInSlot(i, ((ItemStack)player.field_71071_by.field_70462_a.get(i)).func_77946_l());
        }
        return (IItemHandler)ret;
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int pos, boolean equipped) {
        if (!(entity instanceof EntityLivingBase)) {
            return;
        }
        final EntityLivingBase living = (EntityLivingBase)entity;
        final boolean eqLastTick = wasEquipped(stack);
        if (!equipped && living.func_184592_cb() == stack) {
            equipped = true;
        }
        if (eqLastTick != equipped) {
            setEquipped(stack, equipped);
        }
        if (!equipped) {
            final int angles = 360;
            final int segAngles = angles / 12;
            final float shift = (float)(segAngles / 2);
            setRotationBase(stack, getCheckingAngle((EntityLivingBase)entity) - shift);
        }
    }
    
    void tryCraft(final EntityPlayer player, final ItemStack stack, final int slot, final boolean particles, final IItemHandler inv, final boolean validate) {
        final ItemStack itemForPos = getItemForSlot(stack, slot);
        if (itemForPos.func_190926_b()) {
            return;
        }
        ItemStack[] recipe = getCraftingItems(stack, slot);
        if (validate) {
            recipe = validateRecipe(player, stack, recipe, slot);
        }
        if (canCraft(recipe, inv)) {
            doCraft(player, recipe, particles);
        }
    }
    
    private static ItemStack[] validateRecipe(final EntityPlayer player, final ItemStack stack, final ItemStack[] recipe, final int slot) {
        final InventoryCrafting fakeInv = new InventoryCrafting((Container)new ContainerWorkbench(player.field_71071_by, player.field_70170_p, BlockPos.field_177992_a), 3, 3);
        for (int i = 0; i < 9; ++i) {
            fakeInv.func_70299_a(i, recipe[i]);
        }
        final ItemStack result = CraftingManager.func_82787_a(fakeInv, player.field_70170_p);
        if (result.func_190926_b()) {
            assignRecipe(stack, recipe[9], slot);
            return null;
        }
        if (!result.func_77969_a(recipe[9]) || result.func_190916_E() != recipe[9].func_190916_E() || !ItemStack.func_77970_a(recipe[9], result)) {
            assignRecipe(stack, recipe[9], slot);
            return null;
        }
        return recipe;
    }
    
    private static boolean canCraft(final ItemStack[] recipe, final IItemHandler inv) {
        return recipe != null && ItemHandlerHelper.insertItemStacked(inv, recipe[9], true).func_190926_b() && consumeRecipeIngredients(recipe, inv, null);
    }
    
    private static void doCraft(final EntityPlayer player, final ItemStack[] recipe, final boolean particles) {
        consumeRecipeIngredients(recipe, (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.UP), player);
        ItemHandlerHelper.giveItemToPlayer(player, recipe[9]);
        if (!particles) {
            return;
        }
        final Vec3d lookVec3 = player.func_70040_Z();
        final Vector3 centerVector = Vector3.fromEntityCenter((Entity)player).add(lookVec3.field_72450_a * 3.0, 1.3, lookVec3.field_72449_c * 3.0);
        final float m = 0.1f;
        for (int i = 0; i < 4; ++i) {
            Botania.proxy.wispFX(centerVector.x, centerVector.y, centerVector.z, 1.0f, 0.0f, 1.0f, 0.2f + 0.2f * (float)Math.random(), ((float)Math.random() - 0.5f) * m, ((float)Math.random() - 0.5f) * m, ((float)Math.random() - 0.5f) * m);
        }
    }
    
    private static boolean consumeRecipeIngredients(final ItemStack[] recipe, final IItemHandler inv, final EntityPlayer player) {
        for (int i = 0; i < 9; ++i) {
            final ItemStack ingredient = recipe[i];
            if (!ingredient.func_190926_b() && !consumeFromInventory(ingredient, inv, player)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean consumeFromInventory(final ItemStack stack, final IItemHandler inv, final EntityPlayer player) {
        for (int i = 0; i < inv.getSlots(); ++i) {
            final ItemStack stackAt = inv.getStackInSlot(i);
            if (!stackAt.func_190926_b() && stack.func_77969_a(stackAt) && ItemStack.func_77970_a(stack, stackAt)) {
                boolean consume = true;
                final ItemStack container = stackAt.func_77973_b().getContainerItem(stackAt);
                if (!container.func_190926_b()) {
                    if (container == stackAt) {
                        consume = false;
                    }
                    else if (player == null) {
                        ItemHandlerHelper.insertItem(inv, container, false);
                    }
                    else {
                        ItemHandlerHelper.giveItemToPlayer(player, container);
                    }
                }
                if (consume) {
                    inv.extractItem(i, 1, false);
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean onEntitySwing(final EntityLivingBase player, final ItemStack stack) {
        final int segment = getSegmentLookedAt(stack, player);
        if (segment == 0) {
            return false;
        }
        final ItemStack itemForPos = getItemForSlot(stack, segment);
        if (!itemForPos.func_190926_b() && player.func_70093_af()) {
            assignRecipe(stack, itemForPos, segment);
            return true;
        }
        return false;
    }
    
    private static int getSegmentLookedAt(final ItemStack stack, final EntityLivingBase player) {
        getRotationBase(stack);
        final float yaw = getCheckingAngle(player, getRotationBase(stack));
        final int angles = 360;
        final int segAngles = angles / 12;
        for (int seg = 0; seg < 12; ++seg) {
            final float calcAngle = seg * (float)segAngles;
            if (yaw >= calcAngle && yaw < calcAngle + segAngles) {
                return seg;
            }
        }
        return -1;
    }
    
    private static float getCheckingAngle(final EntityLivingBase player) {
        return getCheckingAngle(player, 0.0f);
    }
    
    private static float getCheckingAngle(final EntityLivingBase player, final float base) {
        float yaw = MathHelper.func_76142_g(player.field_70177_z) + 90.0f;
        final int angles = 360;
        final int segAngles = angles / 12;
        final float shift = (float)(segAngles / 2);
        if (yaw < 0.0f) {
            yaw = 180.0f + (180.0f + yaw);
        }
        yaw -= 360.0f - base;
        float angle = 360.0f - yaw + shift;
        if (angle < 0.0f) {
            angle += 360.0f;
        }
        return angle;
    }
    
    public static ItemStack getItemForSlot(final ItemStack stack, final int slot) {
        if (slot == 0) {
            return ItemCraftingHalo.craftingTable;
        }
        if (slot >= 12) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound cmp = getStoredRecipeCompound(stack, slot);
        if (cmp != null) {
            final ItemStack cmpStack = getLastCraftingItem(cmp, 9);
            return cmpStack;
        }
        return ItemStack.field_190927_a;
    }
    
    public static void assignRecipe(final ItemStack stack, final ItemStack itemForPos, final int pos) {
        if (!itemForPos.func_190926_b()) {
            ItemNBTHelper.setCompound(stack, "storedRecipe" + pos, new NBTTagCompound());
        }
        else {
            ItemNBTHelper.setCompound(stack, "storedRecipe" + pos, getLastCraftingCompound(stack, false));
        }
    }
    
    @SubscribeEvent
    public void onItemCrafted(final PlayerEvent.ItemCraftedEvent event) {
        if (!(event.player.field_71070_bA instanceof ContainerCraftingHalo) || !(event.craftMatrix instanceof InventoryCrafting)) {
            return;
        }
        for (int i = 0; i < event.player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = event.player.field_71071_by.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemCraftingHalo) {
                this.saveRecipeToStack(event, stack);
            }
        }
    }
    
    private void saveRecipeToStack(final PlayerEvent.ItemCraftedEvent event, final ItemStack stack) {
        final NBTTagCompound cmp = new NBTTagCompound();
        NBTTagCompound cmp2 = new NBTTagCompound();
        final ItemStack result = CraftingManager.func_82787_a((InventoryCrafting)event.craftMatrix, event.player.field_70170_p);
        if (!result.func_190926_b()) {
            cmp2 = result.func_77955_b(cmp2);
            cmp.func_74782_a("item9", (NBTBase)cmp2);
            for (int i = 0; i < 9; ++i) {
                cmp2 = new NBTTagCompound();
                final ItemStack stackSlot = event.craftMatrix.func_70301_a(i);
                if (!stackSlot.func_190926_b()) {
                    final ItemStack writeStack = stackSlot.func_77946_l();
                    writeStack.func_190920_e(1);
                    cmp2 = writeStack.func_77955_b(cmp2);
                }
                cmp.func_74782_a("item" + i, (NBTBase)cmp2);
            }
        }
        ItemNBTHelper.setCompound(stack, "lastCrafting", cmp);
    }
    
    public static ItemStack[] getLastCraftingItems(final ItemStack stack) {
        return getCraftingItems(stack, 12);
    }
    
    public static ItemStack[] getCraftingItems(final ItemStack stack, final int slot) {
        final ItemStack[] stackArray = new ItemStack[10];
        Arrays.fill(stackArray, ItemStack.field_190927_a);
        final NBTTagCompound cmp = getStoredRecipeCompound(stack, slot);
        if (cmp != null) {
            for (int i = 0; i < stackArray.length; ++i) {
                stackArray[i] = getLastCraftingItem(cmp, i);
            }
        }
        return stackArray;
    }
    
    public static NBTTagCompound getLastCraftingCompound(final ItemStack stack, final boolean nullify) {
        return ItemNBTHelper.getCompound(stack, "lastCrafting", nullify);
    }
    
    public static NBTTagCompound getStoredRecipeCompound(final ItemStack stack, final int slot) {
        return (slot == 12) ? getLastCraftingCompound(stack, true) : ItemNBTHelper.getCompound(stack, "storedRecipe" + slot, true);
    }
    
    public static ItemStack getLastCraftingItem(final ItemStack stack, final int pos) {
        return getLastCraftingItem(getLastCraftingCompound(stack, true), pos);
    }
    
    public static ItemStack getLastCraftingItem(final NBTTagCompound cmp, final int pos) {
        if (cmp == null) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound cmp2 = cmp.func_74775_l("item" + pos);
        if (cmp2 == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(cmp2);
    }
    
    public static boolean wasEquipped(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "equipped", false);
    }
    
    public static void setEquipped(final ItemStack stack, final boolean equipped) {
        ItemNBTHelper.setBoolean(stack, "equipped", equipped);
    }
    
    public static float getRotationBase(final ItemStack stack) {
        return ItemNBTHelper.getFloat(stack, "rotationBase", 0.0f);
    }
    
    public static void setRotationBase(final ItemStack stack, final float rotation) {
        ItemNBTHelper.setFloat(stack, "rotationBase", rotation);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onRenderWorldLast(final RenderWorldLastEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final ItemStack stack = PlayerHelper.getFirstHeldItemClass(player, ItemCraftingHalo.class);
        if (!stack.func_190926_b()) {
            this.render(stack, player, event.getPartialTicks());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void render(final ItemStack stack, final EntityPlayer player, final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Tessellator tess = Tessellator.func_178181_a();
        final double renderPosX = mc.func_175598_ae().field_78725_b;
        final double renderPosY = mc.func_175598_ae().field_78726_c;
        final double renderPosZ = mc.func_175598_ae().field_78723_d;
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final float alpha = ((float)Math.sin((ClientTickHandler.ticksInGame + partialTicks) * 0.2f) * 0.5f + 0.5f) * 0.4f + 0.3f;
        final double posX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
        final double posY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
        final double posZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
        GlStateManager.func_179137_b(posX - renderPosX, posY - renderPosY + player.getDefaultEyeHeight(), posZ - renderPosZ);
        final float base = getRotationBase(stack);
        final int angles = 360;
        final int segAngles = angles / 12;
        final float shift = base - segAngles / 2;
        final float u = 1.0f;
        final float v = 0.25f;
        final float s = 3.0f;
        final float m = 0.8f;
        final float y = v * s * 2.0f;
        float y2 = 0.0f;
        final int segmentLookedAt = getSegmentLookedAt(stack, (EntityLivingBase)player);
        for (int seg = 0; seg < 12; ++seg) {
            boolean inside = false;
            final float rotationAngle = (seg + 0.5f) * segAngles + shift;
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(rotationAngle, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(s * m, -0.75f, 0.0f);
            if (segmentLookedAt == seg) {
                inside = true;
            }
            final ItemStack slotStack = getItemForSlot(stack, seg);
            if (!slotStack.func_190926_b()) {
                mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
                RenderHelper.func_74519_b();
                final float scale = (seg == 0) ? 0.9f : 0.8f;
                GlStateManager.func_179152_a(scale, scale, scale);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b((seg == 0) ? 0.5f : 0.0f, (seg == 0) ? -0.1f : 0.6f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                Minecraft.func_71410_x().func_175599_af().func_181564_a(slotStack, ItemCameraTransforms.TransformType.GUI);
                RenderHelper.func_74518_a();
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            float a = alpha;
            if (inside) {
                a += 0.3f;
                y2 = -y;
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            if (seg % 2 == 0) {
                GlStateManager.func_179131_c(0.6f, 0.6f, 0.6f, a);
            }
            else {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
            }
            GlStateManager.func_179129_p();
            final ItemCraftingHalo item = (ItemCraftingHalo)stack.func_77973_b();
            mc.field_71446_o.func_110577_a(item.getGlowResource());
            tess.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
            for (int i = 0; i < segAngles; ++i) {
                final float ang = i + seg * segAngles + shift;
                double xp = Math.cos(ang * 3.141592653589793 / 180.0) * s;
                double zp = Math.sin(ang * 3.141592653589793 / 180.0) * s;
                tess.func_178180_c().func_181662_b(xp * m, (double)y, zp * m).func_187315_a((double)u, (double)v).func_181675_d();
                tess.func_178180_c().func_181662_b(xp, (double)y2, zp).func_187315_a((double)u, 0.0).func_181675_d();
                xp = Math.cos((ang + 1.0f) * 3.141592653589793 / 180.0) * s;
                zp = Math.sin((ang + 1.0f) * 3.141592653589793 / 180.0) * s;
                tess.func_178180_c().func_181662_b(xp, (double)y2, zp).func_187315_a(0.0, 0.0).func_181675_d();
                tess.func_178180_c().func_181662_b(xp * m, (double)y, zp * m).func_187315_a(0.0, (double)v).func_181675_d();
            }
            y2 = 0.0f;
            tess.func_78381_a();
            GlStateManager.func_179089_o();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    @SideOnly(Side.CLIENT)
    public ResourceLocation getGlowResource() {
        return ItemCraftingHalo.glowTexture;
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderHUD(final ScaledResolution resolution, final EntityPlayer player, final ItemStack stack) {
        final Minecraft mc = Minecraft.func_71410_x();
        final int slot = getSegmentLookedAt(stack, (EntityLivingBase)player);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        if (slot == 0) {
            final String name = ItemCraftingHalo.craftingTable.func_82833_r();
            final int l = mc.field_71466_p.func_78256_a(name);
            final int x = resolution.func_78326_a() / 2 - l / 2;
            final int y = resolution.func_78328_b() / 2 - 65;
            Gui.func_73734_a(x - 6, y - 6, x + l + 6, y + 37, 570425344);
            Gui.func_73734_a(x - 4, y - 4, x + l + 4, y + 35, 570425344);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            mc.func_175599_af().func_180450_b(ItemCraftingHalo.craftingTable, resolution.func_78326_a() / 2 - 8, resolution.func_78328_b() / 2 - 52);
            RenderHelper.func_74518_a();
            mc.field_71466_p.func_175063_a(name, (float)x, (float)y, 16777215);
        }
        else {
            ItemStack[] recipe = getCraftingItems(stack, slot);
            String label = I18n.func_135052_a("botaniamisc.unsetRecipe", new Object[0]);
            boolean setRecipe = false;
            if (recipe[9].func_190926_b()) {
                recipe = getCraftingItems(stack, 12);
            }
            else {
                label = recipe[9].func_82833_r();
                setRecipe = true;
            }
            renderRecipe(resolution, label, recipe, player, setRecipe);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderRecipe(final ScaledResolution resolution, final String label, final ItemStack[] recipe, final EntityPlayer player, final boolean setRecipe) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (!recipe[9].func_190926_b()) {
            final int x = resolution.func_78326_a() / 2 - 45;
            final int y = resolution.func_78328_b() / 2 - 90;
            Gui.func_73734_a(x - 6, y - 6, x + 90 + 6, y + 60, 570425344);
            Gui.func_73734_a(x - 4, y - 4, x + 90 + 4, y + 58, 570425344);
            Gui.func_73734_a(x + 66, y + 14, x + 92, y + 40, 570425344);
            Gui.func_73734_a(x - 2, y - 2, x + 56, y + 56, 570425344);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            for (int i = 0; i < 9; ++i) {
                final ItemStack stack = recipe[i];
                if (!stack.func_190926_b()) {
                    final int xpos = x + i % 3 * 18;
                    final int ypos = y + i / 3 * 18;
                    Gui.func_73734_a(xpos, ypos, xpos + 16, ypos + 16, 570425344);
                    mc.func_175599_af().func_180450_b(stack, xpos, ypos);
                }
            }
            mc.func_175599_af().func_180450_b(recipe[9], x + 72, y + 18);
            mc.func_175599_af().func_175030_a(mc.field_71466_p, recipe[9], x + 72, y + 18);
            RenderHelper.func_74518_a();
        }
        int yoff = 110;
        if (setRecipe && !canCraft(recipe, getFakeInv(player))) {
            final String warning = TextFormatting.RED + I18n.func_135052_a("botaniamisc.cantCraft", new Object[0]);
            mc.field_71466_p.func_175063_a(warning, (float)(resolution.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(warning) / 2), (float)(resolution.func_78328_b() / 2 - yoff), 16777215);
            yoff += 12;
        }
        mc.field_71466_p.func_175063_a(label, (float)(resolution.func_78326_a() / 2 - mc.field_71466_p.func_78256_a(label) / 2), (float)(resolution.func_78328_b() / 2 - yoff), 16777215);
    }
    
    static {
        glowTexture = new ResourceLocation("botania:textures/misc/glow0.png");
        craftingTable = new ItemStack(Blocks.field_150462_ai);
    }
}
