// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.packet.PacketSetItemStack;
import thelm.packagedauto.network.PacketHandler;
import net.minecraft.util.math.MathHelper;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.container.ContainerAmountSpecifying;

public class GuiAmountSpecifying extends GuiContainerTileBase<ContainerAmountSpecifying>
{
    public static final ResourceLocation BACKGROUND;
    private GuiContainerTileBase<?> parent;
    private int containerSlot;
    private ItemStack stack;
    private int maxAmount;
    protected GuiTextField amountField;
    
    public GuiAmountSpecifying(final GuiContainerTileBase<?> parent, final InventoryPlayer playerInventory, final int containerSlot, final ItemStack stack, final int maxAmount) {
        super(new ContainerAmountSpecifying(playerInventory, stack));
        this.field_146999_f = 172;
        this.field_147000_g = 99;
        this.parent = parent;
        this.containerSlot = containerSlot;
        this.stack = stack;
        this.maxAmount = maxAmount;
    }
    
    protected int getDefaultAmount() {
        return this.stack.func_190916_E();
    }
    
    protected int getMaxAmount() {
        return this.maxAmount;
    }
    
    protected int[] getIncrements() {
        return new int[] { 1, 10, 64 };
    }
    
    @Override
    protected ResourceLocation getBackgroundTexture() {
        return GuiAmountSpecifying.BACKGROUND;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        this.func_189646_b((GuiButton)new ButtonSet(0, this.field_147003_i + 114, this.field_147009_r + 22, I18n.func_74838_a("misc.packagedauto.set")));
        this.func_189646_b((GuiButton)new ButtonCancel(0, this.field_147003_i + 114, this.field_147009_r + 22 + 24, I18n.func_74838_a("gui.cancel")));
        (this.amountField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 9, this.field_147009_r + 51, 63, this.field_146289_q.field_78288_b)).func_146185_a(false);
        this.amountField.func_146180_a(String.valueOf(this.getDefaultAmount()));
        this.amountField.func_146193_g(16777215);
        this.amountField.func_175205_a(s -> {
            if (s.isEmpty()) {
                return true;
            }
            try {
                final int amount = Integer.parseInt(s);
                return amount >= 0 && amount <= this.getMaxAmount();
            }
            catch (final NumberFormatException e) {
                return false;
            }
        });
        final int[] increments = this.getIncrements();
        int xx = 7;
        for (int i = 0; i < 3; ++i) {
            final int increment = increments[i];
            final String text = "+" + increment;
            this.func_189646_b((GuiButton)new ButtonIncrement(i, this.field_147003_i + xx, this.field_147009_r + 20, text));
            xx += 34;
        }
        xx = 7;
        for (int i = 0; i < 3; ++i) {
            final int increment = increments[i];
            final String text = "-" + increment;
            this.func_189646_b((GuiButton)new ButtonIncrement(i + 3, this.field_147003_i + xx, this.field_147009_r + this.field_147000_g - 20 - 7, text));
            xx += 34;
        }
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        this.amountField.func_146194_f();
    }
    
    protected void func_146979_b(final int x, final int y) {
        this.field_146289_q.func_78276_b(I18n.func_74838_a("gui.packagedauto.amount_specifying"), 7, 7, 4210752);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.amountField.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            this.close();
            return;
        }
        if ((keyCode == 28 || keyCode == 156) && this.amountField.func_146206_l()) {
            this.onOkButtonPressed(func_146272_n());
            return;
        }
        if (this.amountField.func_146201_a(typedChar, keyCode)) {
            return;
        }
        if (this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyCode) && this.amountField.func_146206_l()) {
            return;
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        if (button instanceof ButtonSet) {
            this.onOkButtonPressed(func_146272_n());
        }
        if (button instanceof ButtonCancel) {
            this.close();
        }
        if (button instanceof ButtonIncrement) {
            final int increment = this.getIncrements()[button.field_146127_k % 3];
            this.onIncrementButtonClicked(increment * ((button.field_146127_k / 3 == 0) ? 1 : -1));
        }
    }
    
    protected void onIncrementButtonClicked(final int increment) {
        int oldAmount = 0;
        try {
            oldAmount = Integer.parseInt(this.amountField.func_146179_b());
        }
        catch (final NumberFormatException ex) {}
        final int newAmount = MathHelper.func_76125_a(oldAmount + increment, 0, this.getMaxAmount());
        this.amountField.func_146180_a(String.valueOf(newAmount));
    }
    
    protected void onOkButtonPressed(final boolean shiftDown) {
        try {
            final int amount = MathHelper.func_76125_a(Integer.parseInt(this.amountField.func_146179_b()), 0, this.maxAmount);
            final ItemStack newStack = this.stack.func_77946_l();
            newStack.func_190920_e(amount);
            PacketHandler.INSTANCE.sendToServer((IMessage)new PacketSetItemStack((short)this.containerSlot, newStack));
            this.close();
        }
        catch (final NumberFormatException ex) {}
    }
    
    public void close() {
        this.field_146297_k.func_147108_a((GuiScreen)this.parent);
    }
    
    public GuiContainerTileBase<?> getParent() {
        return this.parent;
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/amount_specifying.png");
    }
    
    class ButtonSet extends GuiButton
    {
        public ButtonSet(final int buttonId, final int x, final int y, final String text) {
            super(buttonId, x, y, 50, 20, text);
        }
    }
    
    class ButtonCancel extends GuiButton
    {
        public ButtonCancel(final int buttonId, final int x, final int y, final String text) {
            super(buttonId, x, y, 50, 20, text);
        }
    }
    
    class ButtonIncrement extends GuiButton
    {
        public ButtonIncrement(final int buttonId, final int x, final int y, final String text) {
            super(buttonId, x, y, 34, 20, text);
        }
    }
}
