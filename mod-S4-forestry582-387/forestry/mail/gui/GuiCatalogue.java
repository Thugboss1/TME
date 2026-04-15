// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.mail.EnumAddressee;
import forestry.core.config.SessionVars;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import java.util.Iterator;
import forestry.core.gui.widgets.Widget;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import forestry.api.mail.ITradeStationInfo;
import forestry.core.render.ColourProperties;
import org.lwjgl.input.Keyboard;
import forestry.core.utils.Translator;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.widgets.ItemStackWidget;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import forestry.core.gui.GuiForestry;

public class GuiCatalogue extends GuiForestry<ContainerCatalogue>
{
    private static final String boldUnderline;
    private GuiButton buttonFilter;
    private GuiButton buttonUse;
    private final List<ItemStackWidget> tradeInfoWidgets;
    
    public GuiCatalogue(final EntityPlayer player) {
        super(new ResourceLocation("textures/gui/book.png"), new ContainerCatalogue(player));
        this.tradeInfoWidgets = new ArrayList<ItemStackWidget>();
        this.field_146999_f = 192;
        this.field_147000_g = 192;
        this.buttonFilter = new GuiButton(4, this.field_146294_l / 2 - 44, this.field_147009_r + 150, 42, 20, Translator.translateToLocal("for.gui.mail.filter.all"));
        this.buttonUse = new GuiButton(5, this.field_146294_l / 2, this.field_147009_r + 150, 42, 20, Translator.translateToLocal("for.gui.mail.address.copy"));
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        Keyboard.enableRepeatEvents(true);
        this.field_146292_n.add(new GuiButton(2, this.field_146294_l / 2 + 44, this.field_147009_r + 150, 12, 20, ">"));
        this.field_146292_n.add(new GuiButton(3, this.field_146294_l / 2 - 58, this.field_147009_r + 150, 12, 20, "<"));
        this.buttonFilter = new GuiButton(4, this.field_146294_l / 2 - 44, this.field_147009_r + 150, 42, 20, Translator.translateToLocal("for.gui.mail.filter.all"));
        this.field_146292_n.add(this.buttonFilter);
        this.buttonUse = new GuiButton(5, this.field_146294_l / 2, this.field_147009_r + 150, 42, 20, Translator.translateToLocal("for.gui.mail.address.copy"));
        this.field_146292_n.add(this.buttonUse);
    }
    
    @Override
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
        super.func_146281_b();
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.field_146289_q.func_78276_b(String.format("%s / %s", ((ContainerCatalogue)this.container).getPageNumber(), ((ContainerCatalogue)this.container).getPageCount()), this.field_147003_i + this.field_146999_f - 72, this.field_147009_r + 12, ColourProperties.INSTANCE.get("gui.book"));
        this.clearTradeInfoWidgets();
        final ITradeStationInfo tradeInfo = ((ContainerCatalogue)this.container).getTradeInfo();
        if (tradeInfo != null) {
            this.drawTradePreview(tradeInfo, this.field_147003_i + 38, this.field_147009_r + 30);
            this.buttonUse.field_146124_l = tradeInfo.getState().isOk();
        }
        else {
            this.drawNoTrade(this.field_147003_i + 38, this.field_147009_r + 30);
            this.buttonUse.field_146124_l = false;
        }
        this.buttonFilter.field_146126_j = Translator.translateToLocal("for.gui.mail.filter." + ((ContainerCatalogue)this.container).getFilterIdent());
    }
    
    private void drawNoTrade(final int x, final int y) {
        this.field_146289_q.func_78279_b(Translator.translateToLocal("for.gui.mail.notrades"), x, y + 18, 119, ColourProperties.INSTANCE.get("gui.book"));
    }
    
    private void drawTradePreview(final ITradeStationInfo tradeInfo, final int x, final int y) {
        this.field_146289_q.func_78276_b(GuiCatalogue.boldUnderline + tradeInfo.getAddress().getName(), x, y, ColourProperties.INSTANCE.get("gui.book"));
        this.field_146289_q.func_78276_b(String.format(Translator.translateToLocal("for.gui.mail.willtrade"), tradeInfo.getOwner().getName()), x, y + 18, ColourProperties.INSTANCE.get("gui.book"));
        this.addTradeInfoWidget(new ItemStackWidget(this.widgetManager, x - this.field_147003_i, y - this.field_147009_r + 28, tradeInfo.getTradegood()));
        this.field_146289_q.func_78276_b(Translator.translateToLocal("for.gui.mail.tradefor"), x, y + 46, ColourProperties.INSTANCE.get("gui.book"));
        for (int i = 0; i < tradeInfo.getRequired().size(); ++i) {
            final ItemStack itemStack = (ItemStack)tradeInfo.getRequired().get(i);
            this.addTradeInfoWidget(new ItemStackWidget(this.widgetManager, x - this.field_147003_i + i * 18, y - this.field_147009_r + 56, itemStack));
        }
        if (tradeInfo.getState().isOk()) {
            this.field_146289_q.func_78279_b(TextFormatting.DARK_GREEN + tradeInfo.getState().getDescription(), x, y + 82, 119, ColourProperties.INSTANCE.get("gui.book"));
        }
        else {
            this.field_146289_q.func_78279_b(TextFormatting.DARK_RED + tradeInfo.getState().getDescription(), x, y + 82, 119, ColourProperties.INSTANCE.get("gui.book"));
        }
    }
    
    private void addTradeInfoWidget(final ItemStackWidget widget) {
        this.tradeInfoWidgets.add(widget);
        this.widgetManager.add(widget);
    }
    
    private void clearTradeInfoWidgets() {
        for (final Widget widget : this.tradeInfoWidgets) {
            this.widgetManager.remove(widget);
        }
        this.tradeInfoWidgets.clear();
    }
    
    protected void func_146284_a(final GuiButton button) {
        switch (button.field_146127_k) {
            case 0: {
                this.field_146297_k.field_71439_g.func_71053_j();
                break;
            }
            case 2: {
                NetworkUtil.sendToServer(new PacketGuiSelectRequest(0, 0));
                break;
            }
            case 3: {
                NetworkUtil.sendToServer(new PacketGuiSelectRequest(1, 0));
                break;
            }
            case 4: {
                NetworkUtil.sendToServer(new PacketGuiSelectRequest(2, 0));
                break;
            }
            case 5: {
                final ITradeStationInfo info = ((ContainerCatalogue)this.container).getTradeInfo();
                if (info != null) {
                    SessionVars.setStringVar("mail.letter.recipient", info.getAddress().getName());
                    SessionVars.setStringVar("mail.letter.addressee", EnumAddressee.TRADER.toString());
                }
                this.field_146297_k.field_71439_g.func_71053_j();
                break;
            }
        }
    }
    
    @Override
    protected void addLedgers() {
    }
    
    static {
        boldUnderline = TextFormatting.BOLD.toString() + TextFormatting.UNDERLINE;
    }
}
