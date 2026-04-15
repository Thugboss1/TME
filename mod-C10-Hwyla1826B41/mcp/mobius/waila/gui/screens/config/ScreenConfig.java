// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.screens.config;

import java.util.List;
import mcp.mobius.waila.gui.widgets.buttons.ButtonBase;
import mcp.mobius.waila.gui.widgets.buttons.ButtonScreenChange;
import mcp.mobius.waila.gui.widgets.buttons.ButtonContainer;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URI;
import java.awt.Desktop;
import mcp.mobius.waila.gui.events.MouseEvent;
import mcp.mobius.waila.gui.widgets.buttons.ButtonLabel;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import mcp.mobius.waila.gui.interfaces.IWidget;
import mcp.mobius.waila.gui.widgets.LabelFixedFont;
import mcp.mobius.waila.gui.widgets.WidgetGeometry;
import mcp.mobius.waila.gui.interfaces.WAlign;
import mcp.mobius.waila.gui.interfaces.CType;
import mcp.mobius.waila.gui.widgets.LayoutBase;
import net.minecraft.client.gui.GuiScreen;
import mcp.mobius.waila.gui.screens.ScreenBase;

public class ScreenConfig extends ScreenBase
{
    public ScreenConfig(final GuiScreen parent) {
        super(parent);
        final LayoutBase titleInfo = new LayoutBase(this.getRoot());
        titleInfo.setGeometry(new WidgetGeometry(50.0, 20.0, 50.0, 30.0, CType.RELXY, CType.REL_X, WAlign.CENTER, WAlign.CENTER));
        titleInfo.addWidget("HwylaName", new LabelFixedFont(titleInfo, "HWYLA - Here's What You're Looking At"));
        titleInfo.getWidget("HwylaName").setGeometry(new WidgetGeometry(50.0, 0.0, 50.0, 30.0, CType.RELXY, CType.REL_X, WAlign.CENTER, WAlign.CENTER));
        titleInfo.addWidget("HwylaVersion", new LabelFixedFont(titleInfo, "1.12.2 - 1.8.26"));
        titleInfo.getWidget("HwylaVersion").setGeometry(new WidgetGeometry(50.0, 40.0, 50.0, 30.0, CType.RELXY, CType.REL_X, WAlign.CENTER, WAlign.CENTER));
        final List<String> warningCut = Minecraft.func_71410_x().field_71466_p.func_78271_c(I18n.func_135052_a("screen.hwyla.warning", new Object[0]), 200);
        for (int i = 0; i < warningCut.size(); ++i) {
            final String warning = warningCut.get(i);
            titleInfo.addWidget("HwylaWarning" + i, new LabelFixedFont(titleInfo, warning));
            titleInfo.getWidget("HwylaWarning" + i).setGeometry(new WidgetGeometry(50.0, 90.0f + 32.0f * i, 50.0, 30.0, CType.RELXY, CType.REL_X, WAlign.CENTER, WAlign.CENTER));
        }
        this.getRoot().addWidget("TitleInfo", titleInfo);
        this.getRoot().addWidget("HwylaChanges", new ButtonLabel(this.getRoot(), "?") {
            @Override
            public void onMouseClick(final MouseEvent event) {
                try {
                    if (event.button == 0) {
                        final String[] versionSplit = "1.12.2".split("\\.");
                        final String branch = versionSplit[0] + "." + versionSplit[1];
                        try {
                            Desktop.getDesktop().browse(new URI("https://github.com/TehNut/HWYLA/blob/" + branch + "/CHANGES.md"));
                        }
                        catch (final URISyntaxException | IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        this.getRoot().getWidget("HwylaChanges").setGeometry(new WidgetGeometry(2.5, 5.0, 20.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
        this.getRoot().addWidget("ButtonContainer", new ButtonContainer(this.getRoot(), 2, 100, 25.0));
        this.getRoot().getWidget("ButtonContainer").setGeometry(new WidgetGeometry(50.0, 60.0, 50.0, 30.0, CType.RELXY, CType.REL_X, WAlign.CENTER, WAlign.CENTER));
        final ButtonContainer buttonContainer = (ButtonContainer)this.getRoot().getWidget("ButtonContainer");
        buttonContainer.addButton(new ButtonScreenChange(this.getRoot(), "screen.button.waila", new ScreenWailaConfig(this)));
        buttonContainer.addButton(new ButtonScreenChange(this.getRoot(), "screen.button.modules", new ScreenModuleChoice(this)));
        this.getRoot().addWidget("LayoutBack", new LayoutBase(this.getRoot()));
        this.getRoot().getWidget("LayoutBack").setGeometry(new WidgetGeometry(0.0, 80.0, 100.0, 20.0, CType.RELXY, CType.RELXY));
        this.getRoot().getWidget("LayoutBack").addWidget("ButtonBack", new ButtonScreenChange(this.getRoot().getWidget("LayoutBack"), "screen.button.back", this.parent));
        this.getRoot().getWidget("LayoutBack").getWidget("ButtonBack").setGeometry(new WidgetGeometry(50.0, 50.0, 100.0, 20.0, CType.RELXY, CType.ABSXY, WAlign.CENTER, WAlign.CENTER));
    }
}
