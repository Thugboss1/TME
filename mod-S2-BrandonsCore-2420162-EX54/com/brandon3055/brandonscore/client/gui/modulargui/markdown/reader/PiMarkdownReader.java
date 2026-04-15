// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader;

import org.apache.commons.lang3.StringEscapeUtils;
import java.util.regex.Pattern;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RuleVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.EntityVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.StackVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RecipeVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.ImageVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.LinkVisitor;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Element;
import java.io.Reader;
import org.xml.sax.InputSource;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ByteArrayInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.Iterator;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.CellData;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.TableVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.TableDefinition;
import java.util.regex.Matcher;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.PropertyVisitor;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.MarkdownVisitor;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

public class PiMarkdownReader
{
    private static String S;
    private static String tagMatchReg;
    private static String constructorMatchReg;
    private static String propMatchReg;
    private static String propSplit;
    private static String alignReg;
    private static final String LINK = "link";
    private static final String IMG = "img";
    private static final String RECIPE = "recipe";
    private static final String STACK = "stack";
    private static final String ENTITY = "entity";
    private static final String TABLE = "table";
    private static final String RULE = "rule";
    private static final String COLOUR = "colour";
    private final List<String> markdown;
    
    public PiMarkdownReader(final byte[] bytes) {
        this(new String(bytes).split("\n"));
    }
    
    public PiMarkdownReader(final String[] lines) {
        this(Arrays.asList(lines));
    }
    
    public PiMarkdownReader(final List<String> lines) {
        this.markdown = (List<String>)ImmutableList.copyOf((Collection)lines);
    }
    
    public void accept(final MarkdownVisitor visitor) {
        final LinkedList<String> markdownLines = new LinkedList<String>(this.markdown);
        visitor.startVisit();
        while (!markdownLines.isEmpty()) {
            String currentLine = markdownLines.removeFirst();
            visitor.startLine();
            if (currentLine.startsWith("\\//")) {
                currentLine = currentLine.replaceFirst("\\\\", "");
            }
            else if (currentLine.startsWith("//")) {
                visitor.visitComment(currentLine.replaceFirst("//", ""));
                continue;
            }
            final String thisLine = currentLine;
            try {
                while (currentLine.length() > 0) {
                    int nextPart = currentLine.length();
                    Matcher matcher;
                    if ((matcher = this.getTagMatcher("link", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptLink(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("img", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptImg(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("recipe", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptRecipe(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("stack", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptStack(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("entity", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptEntity(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("rule", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            this.acceptRule(visitor, matcher.group());
                            currentLine = matcher.replaceFirst("");
                            continue;
                        }
                        if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    if ((matcher = this.getTagMatcher("table", currentLine)).find()) {
                        final int start = matcher.start();
                        if (start == 0) {
                            final String tagString = matcher.group();
                            currentLine = matcher.replaceFirst("");
                            if (markdownLines.size() < 2) {
                                continue;
                            }
                            final String nextLine = markdownLines.getFirst();
                            TableDefinition definition = this.checkDelimiter(nextLine);
                            if (definition != null) {
                                markdownLines.removeFirst();
                            }
                            else if ((definition = this.checkDelimiter(markdownLines.get(1))) != null) {
                                definition.hasHeading = true;
                                markdownLines.remove(1);
                            }
                            else {
                                if (!nextLine.trim().startsWith("<table")) {
                                    continue;
                                }
                                final LinkedList<String> linesCopy = new LinkedList<String>(markdownLines);
                                final TableHelper helper = new TableHelper();
                                final String tableXML = helper.parseXML(linesCopy, true);
                                if (!helper.tableClosed) {
                                    visitor.visitError("XML table is missing its closing tag! \"</table>\" (must be at the start of the line)");
                                    continue;
                                }
                                this.readXMLTableRows(visitor, tableXML, tagString, currentLine);
                                currentLine = "";
                                new TableHelper().parseXML(markdownLines, true);
                                continue;
                            }
                            final TableVisitor tableVisitor = visitor.visitTable(definition);
                            final String[] props = this.extractProps("table", tagString);
                            this.acceptProps(tableVisitor, props, false);
                            if (!currentLine.isEmpty()) {
                                visitor.visitSkipped(currentLine);
                                currentLine = "";
                            }
                            this.readMDTableRows(tableVisitor, markdownLines, definition);
                            tableVisitor.endVisit();
                            continue;
                        }
                        else if (start > 0 && start < nextPart) {
                            nextPart = start;
                        }
                    }
                    final String nextLine2 = (markdownLines.size() > 1) ? markdownLines.getFirst() : "";
                    if (currentLine.startsWith("#") || isAllChar(nextLine2, '=') || isAllChar(nextLine2, '-')) {
                        int headingType;
                        for (headingType = 0; headingType < currentLine.length() && currentLine.charAt(headingType) == '#'; ++headingType) {}
                        if (headingType == 0) {
                            headingType = (isAllChar(nextLine2, '=') ? 1 : 2);
                            visitor.visitHeading(currentLine, headingType, true);
                            markdownLines.removeFirst();
                            currentLine = "";
                        }
                        else {
                            visitor.visitHeading(trim(currentLine, '#'), headingType, false);
                            currentLine = "";
                        }
                    }
                    else {
                        boolean formatLine = false;
                        if ((matcher = this.getTagMatcher("colour", currentLine)).find()) {
                            final int start2 = matcher.start();
                            if (start2 == 0) {
                                final String tagString2 = matcher.group();
                                try {
                                    this.acceptColour(visitor, tagString2);
                                }
                                catch (final Exception e) {
                                    visitor.visitError("[An error occurred while reading colour tag]: " + e.toString());
                                    visitor.visitSkipped(tagString2);
                                }
                                currentLine = matcher.replaceFirst("");
                                if (currentLine.trim().isEmpty()) {
                                    visitor.visitSkipped(currentLine);
                                    currentLine = "";
                                }
                                formatLine = true;
                            }
                            else if (start2 > 0 && start2 < nextPart) {
                                nextPart = start2;
                            }
                        }
                        if (this.getMatcher("left", PiMarkdownReader.alignReg, currentLine).find()) {
                            visitor.visitAlignment(HAlign.LEFT);
                            currentLine = currentLine.replace("" + PiMarkdownReader.S + "align:left", "");
                            formatLine = true;
                        }
                        else if (this.getMatcher("center", PiMarkdownReader.alignReg, currentLine).find()) {
                            visitor.visitAlignment(HAlign.CENTER);
                            currentLine = currentLine.replace("" + PiMarkdownReader.S + "align:center", "");
                            formatLine = true;
                        }
                        else if (this.getMatcher("right", PiMarkdownReader.alignReg, currentLine).find()) {
                            visitor.visitAlignment(HAlign.RIGHT);
                            currentLine = currentLine.replace("" + PiMarkdownReader.S + "align:right", "");
                            formatLine = true;
                        }
                        if (formatLine) {
                            if (!currentLine.isEmpty()) {
                                while (currentLine.startsWith(" ") && currentLine.length() > 1) {
                                    currentLine = currentLine.substring(1);
                                    visitor.visitSkipped(" ");
                                }
                            }
                            if (!currentLine.trim().isEmpty()) {
                                continue;
                            }
                            visitor.visitSkipped(currentLine);
                            currentLine = "";
                        }
                        else {
                            final String text = currentLine.substring(0, nextPart);
                            currentLine = currentLine.substring(nextPart);
                            visitor.visitText(text);
                        }
                    }
                }
                visitor.endLine();
            }
            catch (final Throwable e2) {
                e2.printStackTrace();
                visitor.visitError("En exception was thrown while reading line: " + thisLine);
            }
        }
        visitor.endVisit();
    }
    
    private void readMDTableRows(final TableVisitor tableVisitor, final LinkedList<String> markdownLines, final TableDefinition definition) {
        int row = 0;
        String nextLine;
        while (!markdownLines.isEmpty() && (nextLine = markdownLines.getFirst()).startsWith("|") && nextLine.length() > 2 && nextLine.substring(1).contains("|")) {
            tableVisitor.visitTableRow(nextLine);
            nextLine = nextLine.trim();
            if (!nextLine.contains("|")) {
                break;
            }
            if (nextLine.startsWith("|") && nextLine.length() > 1) {
                nextLine = nextLine.substring(1);
            }
            if (nextLine.endsWith("|") && nextLine.length() > 1) {
                nextLine = nextLine.substring(0, nextLine.length() - 1);
            }
            final String[] cells = nextLine.split("\\|");
            for (int cellIndex = 0; cellIndex < cells.length; ++cellIndex) {
                String cell = cells[cellIndex];
                if (cell.startsWith(" ") && cell.length() > 1) {
                    cell = cell.substring(1);
                }
                if (cell.endsWith(" ") && cell.length() > 1) {
                    cell = cell.substring(0, cell.length() - 1);
                }
                final CellData data = new CellData(cellIndex, row);
                if (cellIndex < definition.columns.size()) {
                    data.hAlign = definition.columns.get(cellIndex).align;
                }
                final MarkdownVisitor cellVisitor = tableVisitor.getCellVisitor(data);
                new PiMarkdownReader(cell.getBytes()).accept(cellVisitor);
            }
            markdownLines.removeFirst();
            ++row;
        }
    }
    
    private void readXMLTableRows(final MarkdownVisitor visitor, String rawXML, final String tagString, final String currentLine) {
        rawXML = rawXML.substring(0, rawXML.length() - 1);
        TableVisitor tableVisitor = null;
        try {
            final TableDefinition definition = new TableDefinition(true);
            final List<XMLTableElement.Row> rows = this.readTableXML(rawXML, definition);
            tableVisitor = visitor.visitTable(definition);
            final List<CellData> cellDataList = new ArrayList<CellData>();
            int maxColumn = 0;
            for (int rowIndex = 0; rowIndex < rows.size(); ++rowIndex) {
                final XMLTableElement.Row row = rows.get(rowIndex);
                tableVisitor.visitXMLTableRow(rowIndex, row);
                for (int columnIndex = 0; columnIndex < row.cells.size(); ++columnIndex) {
                    final XMLTableElement.Cell cell = row.cells.get(columnIndex);
                    maxColumn = Math.max(maxColumn, columnIndex);
                    cellDataList.add(cell.getCellData(columnIndex, rowIndex));
                }
            }
            if (maxColumn >= definition.columns.size()) {
                throw new TableReadException("Layout Error! The table has " + (maxColumn + 1) + " columns\nbut you have only defined " + definition.columns.size() + " in the column_layout attribute!");
            }
            final String[] props = this.extractProps("table", tagString);
            this.acceptProps(tableVisitor, props, false);
            if (!currentLine.isEmpty()) {
                visitor.visitSkipped(currentLine);
            }
            for (final CellData data : cellDataList) {
                final MarkdownVisitor cellVisitor = tableVisitor.getCellVisitor(data);
                new PiMarkdownReader(data.readerCellContent.getBytes()).accept(cellVisitor);
            }
        }
        catch (final TableReadException e) {
            visitor.visitError("An error occurred while reading XML table!");
            visitor.visitError((e.getMessage() == null) ? e.toString() : e.getMessage());
        }
        catch (final Throwable e2) {
            visitor.visitError("An error occurred while reading XML table!");
            visitor.visitError(e2.toString());
        }
        if (tableVisitor != null) {
            tableVisitor.endVisit();
        }
    }
    
    private List<XMLTableElement.Row> readTableXML(final String rawXML, final TableDefinition definition) throws Exception {
        final DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        final DocumentBuilder builder = docFactory.newDocumentBuilder();
        final ByteArrayInputStream is = new ByteArrayInputStream(rawXML.getBytes());
        final Document document = builder.parse(new InputSource(new InputStreamReader(is)));
        final Element tableE = document.getDocumentElement();
        tableE.getTagName();
        boolean layoutSet = false;
        if (tableE.hasAttribute("column_layout")) {
            final String layoutString = tableE.getAttribute("column_layout");
            final String[] split;
            final String[] columns = split = layoutString.split(",");
            for (String column : split) {
                final boolean dynamic = column.endsWith("*");
                column = column.replace("*", "");
                int width;
                try {
                    width = Integer.parseInt(column);
                }
                catch (final NumberFormatException e) {
                    throw new TableReadException("Invalid column layout specified! \"" + layoutString + "\"\nA valid layout should look something like this\n\"50,1*,2*\" * indicates the width of the column is dynamic relative to the other dynamic columns\nThe number of column width's specified must match the number of columns in the table.");
                }
                definition.addColumn(width, !dynamic, HAlign.LEFT);
            }
            layoutSet = true;
        }
        final List<XMLTableElement.Row> rows = new ArrayList<XMLTableElement.Row>();
        final NodeList rowNodes = tableE.getChildNodes();
        for (int row = 0; row < rowNodes.getLength(); ++row) {
            final Node node = rowNodes.item(row);
            if (node instanceof Element) {
                rows.add(new XMLTableElement.Row((Element)node));
            }
        }
        if (!layoutSet) {
            int columns2 = 0;
            for (final XMLTableElement.Row row2 : rows) {
                columns2 = Math.max(columns2, row2.cells.size());
            }
            for (int i = 0; i < columns2; ++i) {
                definition.addColumn(1, true, HAlign.LEFT);
            }
        }
        return rows;
    }
    
    private void acceptLink(final MarkdownVisitor visitor, final String tagString) {
        final String constructor = this.getConstructor("link", tagString);
        final LinkVisitor propVisitor = visitor.visitLink(constructor);
        final String[] props = this.extractProps("link", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptImg(final MarkdownVisitor visitor, final String tagString) {
        final String constructor = this.getConstructor("img", tagString);
        final ImageVisitor propVisitor = visitor.visitImage(constructor);
        final String[] props = this.extractProps("img", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptRecipe(final MarkdownVisitor visitor, final String tagString) {
        final String constructor = this.getConstructor("recipe", tagString);
        final RecipeVisitor propVisitor = visitor.visitRecipe(constructor);
        final String[] props = this.extractProps("recipe", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptStack(final MarkdownVisitor visitor, final String tagString) {
        final String constructor = this.getConstructor("stack", tagString);
        final StackVisitor propVisitor = visitor.visitStack(constructor);
        final String[] props = this.extractProps("stack", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptEntity(final MarkdownVisitor visitor, final String tagString) {
        final String constructor = this.getConstructor("entity", tagString);
        final EntityVisitor propVisitor = visitor.visitEntity(constructor);
        final String[] props = this.extractProps("entity", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptRule(final MarkdownVisitor visitor, final String tagString) {
        final RuleVisitor propVisitor = visitor.visitRule();
        final String[] props = this.extractProps("rule", tagString);
        this.acceptProps(propVisitor, props, true);
    }
    
    private void acceptColour(final MarkdownVisitor visitor, final String tagString) throws Exception {
        final String constructor = this.getConstructor("colour", tagString);
        visitor.visitColour(readColour(constructor));
    }
    
    private void acceptProps(final PropertyVisitor visitor, final String[] props, final boolean endVisit) {
        visitor.startVisit();
        for (final String prop : props) {
            if (!prop.contains(":")) {
                visitor.visitInvalid(prop, "Invalid property");
            }
            else {
                final String name = prop.substring(0, prop.indexOf(":"));
                String value = prop.substring(prop.indexOf(":") + 1);
                if (value.startsWith("\"") && value.endsWith("\"") && value.length() > 2) {
                    value = value.substring(1).substring(0, value.length() - 2);
                }
                final boolean isr = value.endsWith("%");
                try {
                    final String s = name;
                    switch (s) {
                        case "size": {
                            visitor.visitSize(Integer.parseInt(isr ? value.replace("%", "") : value), isr);
                            break;
                        }
                        case "width": {
                            visitor.visitWidth(Integer.parseInt(isr ? value.replace("%", "") : value), isr);
                            break;
                        }
                        case "height": {
                            visitor.visitHeight(Integer.parseInt(value));
                            break;
                        }
                        case "tooltip": {
                            final List<String> toolTip = new ArrayList<String>();
                            if (!value.isEmpty()) {
                                if (value.contains("\\n")) {
                                    toolTip.addAll(Arrays.asList(value.split("(\\\\n)")));
                                }
                                else {
                                    toolTip.add(value);
                                }
                                visitor.visitTooltip(toolTip);
                                break;
                            }
                            break;
                        }
                        case "enable_tooltip": {
                            visitor.visitEnabledTooltip(this.parseBoolean(value));
                            break;
                        }
                        case "align": {
                            final String lowerCase = value.toLowerCase();
                            switch (lowerCase) {
                                case "left": {
                                    visitor.visitAlignment(HAlign.LEFT);
                                    break;
                                }
                                case "center": {
                                    visitor.visitAlignment(HAlign.CENTER);
                                    break;
                                }
                                case "right": {
                                    visitor.visitAlignment(HAlign.RIGHT);
                                    break;
                                }
                                default: {
                                    throw new Exception("Invalid alignment! expected left, center or right but got " + value);
                                }
                            }
                            break;
                        }
                        case "vert_align": {
                            final String lowerCase2 = value.toLowerCase();
                            switch (lowerCase2) {
                                case "top": {
                                    visitor.visitVertAlign(VAlign.TOP);
                                    break;
                                }
                                case "middle": {
                                    visitor.visitVertAlign(VAlign.MIDDLE);
                                    break;
                                }
                                case "bottom": {
                                    visitor.visitVertAlign(VAlign.BOTTOM);
                                    break;
                                }
                                default: {
                                    throw new Exception("Invalid vertical alignment! expected top, middle or bottom but got " + value);
                                }
                            }
                            break;
                        }
                        case "colour": {
                            visitor.visitColour(readColour(value));
                            break;
                        }
                        case "colour_hover": {
                            visitor.visitColourHover(readColour(value));
                            break;
                        }
                        case "border_colour": {
                            visitor.visitBorderColour(readColour(value));
                            break;
                        }
                        case "border_colour_hover": {
                            visitor.visitBorderColourHover(readColour(value));
                            break;
                        }
                        case "padding": {
                            visitor.visitPadding(Integer.parseInt(value));
                            break;
                        }
                        case "left_pad": {
                            visitor.visitLeftPad(Integer.parseInt(value));
                            break;
                        }
                        case "right_pad": {
                            visitor.visitRightPad(Integer.parseInt(value));
                            break;
                        }
                        case "top_pad": {
                            visitor.visitTopPad(Integer.parseInt(value));
                            break;
                        }
                        case "bottom_pad": {
                            visitor.visitBottomPad(Integer.parseInt(value));
                            break;
                        }
                        case "link_style": {
                            ((LinkVisitor)visitor).visitLinkStyle(value);
                            break;
                        }
                        case "alt_text": {
                            ((LinkVisitor)visitor).visitAltText(value);
                            break;
                        }
                        case "link_to": {
                            ((ImageVisitor)visitor).visitLinkTo(value);
                            break;
                        }
                        case "spacing": {
                            ((RecipeVisitor)visitor).visitSpacing(Integer.parseInt(value));
                            break;
                        }
                        case "draw_slot": {
                            ((StackVisitor)visitor).visitDrawSlot(this.parseBoolean(value));
                            break;
                        }
                        case "x_offset": {
                            ((EntityVisitor)visitor).visitXOffset(Integer.parseInt(value));
                            break;
                        }
                        case "y_offset": {
                            ((EntityVisitor)visitor).visitYOffset(Integer.parseInt(value));
                            break;
                        }
                        case "rotate_speed": {
                            ((EntityVisitor)visitor).visitRotateSpeed(Double.parseDouble(value));
                            break;
                        }
                        case "rotation": {
                            ((EntityVisitor)visitor).visitRotation(Double.parseDouble(value));
                            break;
                        }
                        case "scale": {
                            ((EntityVisitor)visitor).visitScale(Double.parseDouble(value));
                            break;
                        }
                        case "track_mouse": {
                            ((EntityVisitor)visitor).visitTrackMouse(this.parseBoolean(value));
                            break;
                        }
                        case "draw_name": {
                            ((EntityVisitor)visitor).visitDrawName(this.parseBoolean(value));
                            break;
                        }
                        case "animate": {
                            ((EntityVisitor)visitor).visitAnimate(this.parseBoolean(value));
                            break;
                        }
                        case "main_hand": {
                            ((EntityVisitor)visitor).visitMainHand(value);
                            break;
                        }
                        case "off_hand": {
                            ((EntityVisitor)visitor).visitOffHand(value);
                            break;
                        }
                        case "head": {
                            ((EntityVisitor)visitor).visitHead(value);
                            break;
                        }
                        case "chest": {
                            ((EntityVisitor)visitor).visitChest(value);
                            break;
                        }
                        case "legs": {
                            ((EntityVisitor)visitor).visitLegs(value);
                            break;
                        }
                        case "boots": {
                            ((EntityVisitor)visitor).visitBoots(value);
                            break;
                        }
                        case "heading_colour": {
                            ((TableVisitor)visitor).visitHeadingColour(readColour(value));
                            break;
                        }
                        case "render_cells": {
                            ((TableVisitor)visitor).visitRenderCells(this.parseBoolean(value));
                            break;
                        }
                        default: {
                            visitor.visitInvalid(prop, "Unknown property");
                            break;
                        }
                    }
                }
                catch (final ClassCastException e) {
                    visitor.visitInvalid(prop, "Not supported by this tag");
                }
                catch (final Exception e2) {
                    visitor.visitInvalid(prop, e2.getMessage());
                }
            }
        }
        if (endVisit) {
            visitor.endVisit();
        }
    }
    
    public Matcher getTagMatcher(final String tag, final String line) {
        final Pattern pattern = Pattern.compile(String.format(PiMarkdownReader.tagMatchReg, tag));
        return pattern.matcher(line);
    }
    
    public Matcher getMatcher(final String tag, final String regex, final String line) {
        final Pattern pattern = Pattern.compile(String.format(regex, tag));
        return pattern.matcher(line);
    }
    
    public Matcher getConstructorMatcher(final String tag, final String tagString) {
        final Pattern pattern = Pattern.compile(String.format(PiMarkdownReader.constructorMatchReg, tag));
        return pattern.matcher(tagString);
    }
    
    public String getConstructor(final String tag, final String tagString) {
        final Matcher constructorMatch = this.getConstructorMatcher(tag, tagString);
        return constructorMatch.find() ? constructorMatch.group() : "";
    }
    
    public String[] extractProps(final String tag, final String tagString) {
        final Pattern pattern = Pattern.compile(String.format(PiMarkdownReader.propMatchReg, tag));
        final Matcher matcher = pattern.matcher(tagString);
        if (matcher.find()) {
            final String rawProps = matcher.group();
            return rawProps.split(PiMarkdownReader.propSplit);
        }
        return new String[0];
    }
    
    public boolean parseBoolean(final String value) throws Exception {
        if (value.equals("true")) {
            return true;
        }
        if (value.equals("false")) {
            return false;
        }
        throw new Exception("Expected boolean got " + value);
    }
    
    public static int readColour(String input) throws Exception {
        if (input.startsWith("0x") || input.startsWith("#")) {
            input = input.replace("0x", "").replace("#", "");
            return parseHex(input, false);
        }
        if (!input.contains(",")) {
            throw new NumberFormatException("Number must be a hex using the format 0xRRGGBB or #RRGGBB");
        }
        final String[] vals = input.split(",");
        if (vals.length != 3) {
            throw new NumberFormatException("Number must be a hex using the format 0xRRGGBB or #RRGGBB");
        }
        final int r = vals[0].contains(".") ? ((int)(Double.parseDouble(vals[0]) * 255.0)) : Integer.parseInt(vals[0]);
        final int g = vals[1].contains(".") ? ((int)(Double.parseDouble(vals[1]) * 255.0)) : Integer.parseInt(vals[1]);
        final int b = vals[2].contains(".") ? ((int)(Double.parseDouble(vals[2]) * 255.0)) : Integer.parseInt(vals[2]);
        return r << 16 | g << 8 | b;
    }
    
    public static int parseHex(final String s, final boolean catchException) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        return (int)Long.parseLong(s, 16);
    }
    
    public static boolean isAllChar(final String input, final char target) {
        if (input.length() == 0) {
            return false;
        }
        for (int i = 0; i < input.length(); ++i) {
            if (input.charAt(i) != target) {
                return false;
            }
        }
        return true;
    }
    
    public static String trim(final String input, final char target) {
        if (input.length() == 0) {
            return input;
        }
        int start;
        for (start = 0; start + 1 < input.length() && input.charAt(start) == target; ++start) {}
        if (input.charAt(start) == ' ' && start + 1 < input.length()) {
            ++start;
        }
        return input.substring(start);
    }
    
    private TableDefinition checkDelimiter(final String input) {
        final TableDefinition definition = new TableDefinition(false);
        String line = input.trim();
        if (line.length() < 2) {
            return null;
        }
        if (line.startsWith("|")) {
            line = line.substring(1);
        }
        final String[] split;
        final String[] divs = split = line.split("\\|");
        for (String div : split) {
            boolean leftColon = false;
            div = div.trim();
            if (div.length() == 0) {
                return null;
            }
            if (div.startsWith(":")) {
                leftColon = true;
                div = div.substring(1);
                if (div.length() == 0) {
                    return null;
                }
            }
            if (div.startsWith("n")) {
                boolean rightBinding = false;
                if (div.endsWith(":")) {
                    div = div.substring(0, div.length() - 1);
                    rightBinding = true;
                }
                try {
                    definition.addColumn(Integer.parseInt(div.substring(1)), true, getColumnAlign(leftColon, rightBinding));
                }
                catch (final Exception e) {
                    return null;
                }
            }
            else {
                for (int index = 0; index < div.length(); ++index) {
                    final char charAt = div.charAt(index);
                    if (charAt != '-' && charAt != ' ' && charAt != ':') {
                        return null;
                    }
                    if (charAt == ' ' && index + 1 < div.length()) {
                        return null;
                    }
                    if (charAt == ' ' || charAt == ':' || index + 1 == div.length()) {
                        definition.addColumn(Math.max(index, 1), false, getColumnAlign(leftColon, charAt == ':'));
                        break;
                    }
                }
            }
        }
        return definition.setRawMDDeliminator(input);
    }
    
    public static HAlign getColumnAlign(final boolean leftBind, final boolean rightBind) {
        if (leftBind) {
            return rightBind ? HAlign.CENTER : HAlign.LEFT;
        }
        return rightBind ? HAlign.RIGHT : HAlign.CENTER;
    }
    
    static {
        PiMarkdownReader.S = "§";
        PiMarkdownReader.tagMatchReg = "(?<=[^\\\\]|^)(" + PiMarkdownReader.S + "%1$s\\[[^" + PiMarkdownReader.S + "]*]\\{[^" + PiMarkdownReader.S + "]*})|(?<=[^\\\\]|^)(" + PiMarkdownReader.S + "%1$s\\[[^" + PiMarkdownReader.S + " ]*])|(?<=[^\\\\]|^)(" + PiMarkdownReader.S + "%1$s\\{[^" + PiMarkdownReader.S + " ]*})";
        PiMarkdownReader.constructorMatchReg = "(?<=" + PiMarkdownReader.S + "%1$s\\[)(.*)(?=][{])|(?<=" + PiMarkdownReader.S + "%1$s\\[)(.*)(?=])";
        PiMarkdownReader.propMatchReg = "(?<=]\\{)(.*)(?=})|(?<=" + PiMarkdownReader.S + "%1$s\\{)(.*)(?=})";
        PiMarkdownReader.propSplit = "(?!\\B\"[^\"]*),(?![^\"]*\"\\B)";
        PiMarkdownReader.alignReg = "(?<=[^\\\\]|^)(" + PiMarkdownReader.S + "align:%1$s)";
    }
    
    public static class XMLTableElement
    {
        public int colour;
        public boolean colourSet;
        public int lPad;
        public int rPad;
        public int tPad;
        public int bPad;
        public HAlign hAlign;
        public VAlign vAlign;
        
        public XMLTableElement() {
            this.colour = 0;
            this.colourSet = false;
            this.lPad = -9999;
            this.rPad = -9999;
            this.tPad = -9999;
            this.bPad = -9999;
            this.hAlign = null;
            this.vAlign = null;
        }
        
        protected void readAttributes(final Element element, final XMLTableElement parent) throws Exception {
            if (parent != null) {
                this.colour = parent.colour;
                this.colourSet = parent.colourSet;
                this.lPad = parent.lPad;
                this.rPad = parent.rPad;
                this.tPad = parent.tPad;
                this.bPad = parent.bPad;
                this.hAlign = parent.hAlign;
                this.vAlign = parent.vAlign;
            }
            if (element.hasAttribute("colour")) {
                this.colourSet = true;
                this.colour = PiMarkdownReader.readColour(element.getAttribute("colour"));
            }
            if (element.hasAttribute("padding")) {
                final String paddingAttrib = element.getAttribute("padding");
                final String[] sValues = paddingAttrib.split(",");
                final int[] values = new int[sValues.length];
                for (int i = 0; i < sValues.length; ++i) {
                    values[i] = Integer.parseInt(sValues[i]);
                }
                try {
                    this.tPad = values[0];
                    this.rPad = ((values.length > 1) ? values[1] : values[0]);
                    this.bPad = ((values.length > 2) ? values[2] : values[0]);
                    this.lPad = ((values.length == 4) ? values[3] : ((values.length > 1) ? values[1] : values[0]));
                }
                catch (final Throwable e) {
                    throw new TableReadException("Invalid padding attribute: \"" + paddingAttrib + "\"\nValid formats are \"n\", \"n,n\", \"n,n,n\" or \"n,n,n,n\" Where n is the padding value as an integer.\nThe values specified apply to:\n\"<all sides>\", \"<top & bottom>,<right & left>\",\n\"<top>,<right & left>,<bottom>\" or \"<top>,<right>,<bottom>,<left>\"");
                }
            }
            if (element.hasAttribute("align")) {
                String alignString = element.getAttribute("align");
                if (alignString.contains("left")) {
                    this.hAlign = HAlign.LEFT;
                    alignString = alignString.replace("left", "");
                }
                else if (alignString.contains("center")) {
                    this.hAlign = HAlign.CENTER;
                    alignString = alignString.replace("center", "");
                }
                else if (alignString.contains("right")) {
                    this.hAlign = HAlign.RIGHT;
                    alignString = alignString.replace("right", "");
                }
                if (alignString.contains("top")) {
                    this.vAlign = VAlign.TOP;
                    alignString = alignString.replace("top", "");
                }
                else if (alignString.contains("middle")) {
                    this.vAlign = VAlign.MIDDLE;
                    alignString = alignString.replace("middle", "");
                }
                else if (alignString.contains("bottom")) {
                    this.vAlign = VAlign.BOTTOM;
                    alignString = alignString.replace("bottom", "");
                }
                alignString = alignString.replaceAll(" ", "").replaceAll("-", "");
                if (!alignString.isEmpty()) {
                    throw new TableReadException("Detected invalid characters in alignment attribute: " + alignString + "\nAnd example of a valid alignment is \"top\" or \"left\" or \"top left\" or \"bottom-right\"\nValid horizontal alignments are left, center and right\nValid vertical alignments are tob, middle and bottom");
                }
            }
        }
        
        public static class Row extends XMLTableElement
        {
            public List<Cell> cells;
            
            public Row(final Element rowE) throws Exception {
                this.cells = new ArrayList<Cell>();
                final String tag = rowE.getTagName();
                if (!tag.equals("tr")) {
                    throw new TableReadException("Found <" + tag + "> Tag where <tr> tag was expected!");
                }
                this.readAttributes(rowE, null);
                final NodeList cellNodes = rowE.getChildNodes();
                for (int cell = 0; cell < cellNodes.getLength(); ++cell) {
                    final Node node = cellNodes.item(cell);
                    if (node instanceof Element) {
                        this.cells.add(new Cell(this, (Element)node));
                    }
                }
            }
        }
        
        private static class Cell extends XMLTableElement
        {
            public String cellContent;
            
            public Cell(final Row row, final Element cellE) throws Exception {
                final String tag = cellE.getTagName();
                if (tag.equals("td")) {
                    this.readAttributes(cellE, row);
                    this.cellContent = cellE.getTextContent();
                    if (this.cellContent.startsWith("\n") && this.cellContent.length() > 1) {
                        this.cellContent = this.cellContent.substring(1);
                    }
                    while (this.cellContent.endsWith("\t") && this.cellContent.length() > 1) {
                        this.cellContent = this.cellContent.substring(0, this.cellContent.length() - 1);
                    }
                    if (this.cellContent.endsWith("\n") && this.cellContent.length() > 1) {
                        this.cellContent = this.cellContent.substring(0, this.cellContent.length() - 1);
                    }
                    return;
                }
                if (tag.equals("th")) {
                    throw new TableReadException("<th> tag is not supported as it is not needed. If you want to format this as a heading cell then just do so via cell/row colour");
                }
                throw new TableReadException("Found <" + tag + "> Tag where <td> tag was expected!");
            }
            
            public CellData getCellData(final int column, final int row) {
                final CellData data = new CellData(column, row);
                data.colour = this.colour;
                data.colourSet = this.colourSet;
                data.lPad = this.lPad;
                data.rPad = this.rPad;
                data.tPad = this.tPad;
                data.bPad = this.bPad;
                if (this.hAlign != null) {
                    data.hAlign = this.hAlign;
                }
                if (this.vAlign != null) {
                    data.vAlign = this.vAlign;
                }
                data.readerCellContent = this.cellContent;
                return data;
            }
        }
    }
    
    protected static class TableReadException extends Exception
    {
        public TableReadException(final String message) {
            super(message);
        }
    }
    
    private static class TableHelper
    {
        public boolean tableClosed;
        
        private TableHelper() {
            this.tableClosed = false;
        }
        
        public String parseXML(final LinkedList<String> markdownLines, final boolean isRoot) {
            final StringBuilder xmlBuilder = new StringBuilder();
            String next = markdownLines.removeFirst();
            xmlBuilder.append(next).append("\n");
            while (!markdownLines.isEmpty()) {
                next = markdownLines.removeFirst();
                if (next.trim().startsWith("<table")) {
                    markdownLines.addFirst(next);
                    next = new TableHelper().parseXML(markdownLines, false);
                }
                xmlBuilder.append(next).append("\n");
                if (next.trim().endsWith("</table>")) {
                    this.tableClosed = true;
                    String xml = xmlBuilder.toString();
                    if (!isRoot) {
                        xml = StringEscapeUtils.escapeXml11(xml);
                    }
                    return xml;
                }
            }
            return xmlBuilder.toString();
        }
    }
}
