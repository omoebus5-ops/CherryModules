package com.makemoremoney.juggler2;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here

import javax.sound.midi.ShortMessage;
import java.util.ArrayList;

import com.makemoremoney.triggerclass.*;
import com.makemoremoney.gateprocessorclass.*;
import com.makemoremoney.sceneselectorclass.*;
//[/user-imports]


public class Juggler2 extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

@SuppressWarnings("this-escape") 
public Juggler2( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Juggler 2", ModuleType.ModuleType_Sequencers, 5.2 );

   InitializeControls();
   InitializeControls2();


   canBeBypassed = false;
   SetSkin( "0dc583877d9f4ba0aea0871e7a19ba1c" );
}

void InitializeControls()
{

   rectangle1 = new VoltageRectangle( "rectangle1", "rectangle1", this );
   AddComponent( rectangle1 );
   rectangle1.SetWantsMouseNotifications( false );
   rectangle1.SetPosition( 0, 0 );
   rectangle1.SetSize( 331, 197 );
   rectangle1.SetRectangleColor( new Color( 0, 0, 0, 63 ) );
   rectangle1.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle1.SetBorderSize( 0 );
   rectangle1.SetCornerSize( 0 );

   rectangle4 = new VoltageRectangle( "rectangle4", "rectangle4", this );
   AddComponent( rectangle4 );
   rectangle4.SetWantsMouseNotifications( false );
   rectangle4.SetPosition( 7, 320 );
   rectangle4.SetSize( 267, 38 );
   rectangle4.SetRectangleColor( new Color( 148, 125, 165, 255 ) );
   rectangle4.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle4.SetBorderSize( 0 );
   rectangle4.SetCornerSize( 0 );

   rectangle7 = new VoltageRectangle( "rectangle7", "rectangle7", this );
   AddComponent( rectangle7 );
   rectangle7.SetWantsMouseNotifications( false );
   rectangle7.SetPosition( 94, 241 );
   rectangle7.SetSize( 88, 75 );
   rectangle7.SetRectangleColor( new Color( 59, 68, 97, 192 ) );
   rectangle7.SetBorderColor( new Color( 255, 255, 255, 80 ) );
   rectangle7.SetBorderSize( 1 );
   rectangle7.SetCornerSize( 0 );

   rectangle6 = new VoltageRectangle( "rectangle6", "rectangle6", this );
   AddComponent( rectangle6 );
   rectangle6.SetWantsMouseNotifications( false );
   rectangle6.SetPosition( 184, 241 );
   rectangle6.SetSize( 90, 75 );
   rectangle6.SetRectangleColor( new Color( 59, 68, 97, 192 ) );
   rectangle6.SetBorderColor( new Color( 255, 255, 255, 80 ) );
   rectangle6.SetBorderSize( 1 );
   rectangle6.SetCornerSize( 0 );

   rectangle8 = new VoltageRectangle( "rectangle8", "rectangle8", this );
   AddComponent( rectangle8 );
   rectangle8.SetWantsMouseNotifications( false );
   rectangle8.SetPosition( 331, 6 );
   rectangle8.SetSize( 42, 185 );
   rectangle8.SetRectangleColor( new Color( 148, 125, 165, 255 ) );
   rectangle8.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle8.SetBorderSize( 0 );
   rectangle8.SetCornerSize( 0 );

   duLine13 = new VoltageLine( "duLine13", "duLine13", this );
   AddComponent( duLine13 );
   duLine13.SetWantsMouseNotifications( true );
   duLine13.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine13.SetLineWidth( (float)5 );
   duLine13.SetStartPosition( 217, 89 );
   duLine13.SetEndPosition( 217, 69 );
   duLine13.SetHasArrow( true );
   duLine13.SetArrowWidth( (float)10 );
   duLine13.SetArrowLength( (float)12 );

   rectangle19 = new VoltageRectangle( "rectangle19", "rectangle19", this );
   AddComponent( rectangle19 );
   rectangle19.SetWantsMouseNotifications( false );
   rectangle19.SetPosition( 0, 199 );
   rectangle19.SetSize( 7, 159 );
   rectangle19.SetRectangleColor( new Color( 69, 62, 100, 128 ) );
   rectangle19.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle19.SetBorderSize( 0 );
   rectangle19.SetCornerSize( 0 );

   rectangle9 = new VoltageRectangle( "rectangle17", "rectangle9", this );
   AddComponent( rectangle9 );
   rectangle9.SetWantsMouseNotifications( false );
   rectangle9.SetPosition( 94, 199 );
   rectangle9.SetSize( 68, 40 );
   rectangle9.SetRectangleColor( new Color( 59, 68, 97, 192 ) );
   rectangle9.SetBorderColor( new Color( 255, 255, 255, 119 ) );
   rectangle9.SetBorderSize( 1 );
   rectangle9.SetCornerSize( 0 );

   rectangle5 = new VoltageRectangle( "rectangle5", "rectangle5", this );
   AddComponent( rectangle5 );
   rectangle5.SetWantsMouseNotifications( false );
   rectangle5.SetPosition( 7, 199 );
   rectangle5.SetSize( 84, 117 );
   rectangle5.SetRectangleColor( new Color( 148, 125, 165, 255 ) );
   rectangle5.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle5.SetBorderSize( 0 );
   rectangle5.SetCornerSize( 0 );

   rectangle3 = new VoltageRectangle( "rectangle3", "rectangle3", this );
   AddComponent( rectangle3 );
   rectangle3.SetWantsMouseNotifications( false );
   rectangle3.SetPosition( 277, 266 );
   rectangle3.SetSize( 94, 92 );
   rectangle3.SetRectangleColor( new Color( 148, 125, 165, 255 ) );
   rectangle3.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle3.SetBorderSize( 0 );
   rectangle3.SetCornerSize( 0 );

   sceneMarker1 = new VoltageRectangle( "rectangle9", "Scene Marker 1", this );
   AddComponent( sceneMarker1 );
   sceneMarker1.SetWantsMouseNotifications( false );
   sceneMarker1.SetPosition( 87, 328 );
   sceneMarker1.SetSize( 23, 23 );
   sceneMarker1.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker1.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker1.SetBorderSize( 1 );
   sceneMarker1.SetCornerSize( 0 );

   udLine0 = new VoltageLine( "udLine0", "udLine0", this );
   AddComponent( udLine0 );
   udLine0.SetWantsMouseNotifications( true );
   udLine0.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine0.SetLineWidth( (float)5 );
   udLine0.SetStartPosition( 25, 29 );
   udLine0.SetEndPosition( 25, 49 );
   udLine0.SetHasArrow( true );
   udLine0.SetArrowWidth( (float)10 );
   udLine0.SetArrowLength( (float)12 );

   udLine28 = new VoltageLine( "udLine28", "udLine28", this );
   AddComponent( udLine28 );
   udLine28.SetWantsMouseNotifications( true );
   udLine28.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine28.SetLineWidth( (float)5 );
   udLine28.SetStartPosition( 187, 149 );
   udLine28.SetEndPosition( 187, 169 );
   udLine28.SetHasArrow( true );
   udLine28.SetArrowWidth( (float)10 );
   udLine28.SetArrowLength( (float)12 );

   udLine24 = new VoltageLine( "udLine24", "udLine24", this );
   AddComponent( udLine24 );
   udLine24.SetWantsMouseNotifications( true );
   udLine24.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine24.SetLineWidth( (float)5 );
   udLine24.SetStartPosition( 27, 149 );
   udLine24.SetEndPosition( 27, 169 );
   udLine24.SetHasArrow( true );
   udLine24.SetArrowWidth( (float)10 );
   udLine24.SetArrowLength( (float)12 );

   udLine16 = new VoltageLine( "udLine16", "udLine16", this );
   AddComponent( udLine16 );
   udLine16.SetWantsMouseNotifications( true );
   udLine16.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine16.SetLineWidth( (float)5 );
   udLine16.SetStartPosition( 27, 109 );
   udLine16.SetEndPosition( 27, 129 );
   udLine16.SetHasArrow( true );
   udLine16.SetArrowWidth( (float)10 );
   udLine16.SetArrowLength( (float)12 );

   udLine7 = new VoltageLine( "udLine7", "udLine7", this );
   AddComponent( udLine7 );
   udLine7.SetWantsMouseNotifications( true );
   udLine7.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine7.SetLineWidth( (float)5 );
   udLine7.SetStartPosition( 307, 29 );
   udLine7.SetEndPosition( 307, 49 );
   udLine7.SetHasArrow( true );
   udLine7.SetArrowWidth( (float)10 );
   udLine7.SetArrowLength( (float)12 );

   udLine6 = new VoltageLine( "udLine6", "udLine6", this );
   AddComponent( udLine6 );
   udLine6.SetWantsMouseNotifications( true );
   udLine6.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine6.SetLineWidth( (float)5 );
   udLine6.SetStartPosition( 267, 29 );
   udLine6.SetEndPosition( 267, 49 );
   udLine6.SetHasArrow( true );
   udLine6.SetArrowWidth( (float)10 );
   udLine6.SetArrowLength( (float)12 );

   udLine5 = new VoltageLine( "udLine5", "udLine5", this );
   AddComponent( udLine5 );
   udLine5.SetWantsMouseNotifications( true );
   udLine5.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine5.SetLineWidth( (float)5 );
   udLine5.SetStartPosition( 227, 29 );
   udLine5.SetEndPosition( 227, 49 );
   udLine5.SetHasArrow( true );
   udLine5.SetArrowWidth( (float)10 );
   udLine5.SetArrowLength( (float)12 );

   udLine4 = new VoltageLine( "udLine4", "udLine4", this );
   AddComponent( udLine4 );
   udLine4.SetWantsMouseNotifications( true );
   udLine4.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine4.SetLineWidth( (float)5 );
   udLine4.SetStartPosition( 187, 29 );
   udLine4.SetEndPosition( 187, 49 );
   udLine4.SetHasArrow( true );
   udLine4.SetArrowWidth( (float)10 );
   udLine4.SetArrowLength( (float)12 );

   udLine1 = new VoltageLine( "udLine1", "udLine1", this );
   AddComponent( udLine1 );
   udLine1.SetWantsMouseNotifications( true );
   udLine1.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine1.SetLineWidth( (float)5 );
   udLine1.SetStartPosition( 67, 29 );
   udLine1.SetEndPosition( 67, 49 );
   udLine1.SetHasArrow( true );
   udLine1.SetArrowWidth( (float)10 );
   udLine1.SetArrowLength( (float)12 );

   udLine3 = new VoltageLine( "udLine3", "udLine3", this );
   AddComponent( udLine3 );
   udLine3.SetWantsMouseNotifications( true );
   udLine3.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine3.SetLineWidth( (float)5 );
   udLine3.SetStartPosition( 147, 29 );
   udLine3.SetEndPosition( 147, 49 );
   udLine3.SetHasArrow( true );
   udLine3.SetArrowWidth( (float)10 );
   udLine3.SetArrowLength( (float)12 );

   udLine2 = new VoltageLine( "udLine2", "udLine2", this );
   AddComponent( udLine2 );
   udLine2.SetWantsMouseNotifications( true );
   udLine2.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine2.SetLineWidth( (float)5 );
   udLine2.SetStartPosition( 107, 29 );
   udLine2.SetEndPosition( 107, 49 );
   udLine2.SetHasArrow( true );
   udLine2.SetArrowWidth( (float)10 );
   udLine2.SetArrowLength( (float)12 );

   modeButtonPlus = new VoltageButton( "ModeButtonPlus", "Mode Button Plus", this );
   AddComponent( modeButtonPlus );
   modeButtonPlus.SetWantsMouseNotifications( true );
   modeButtonPlus.SetPosition( 142, 270 );
   modeButtonPlus.SetSize( 23, 17 );
   modeButtonPlus.SetSkin( "White Organ-Style" );
   modeButtonPlus.ShowOverlay( true );
   modeButtonPlus.SetOverlayText( "►" );
   modeButtonPlus.SetOverlayTextFont( "Arial Black", 20, false, false );
   modeButtonPlus.SetOverlayTextColor( new Color( 6, 6, 6 ) );
   modeButtonPlus.SetOverlayArea( 0, 0, 0, 0 );
   modeButtonPlus.SetOverlayTextJustification( VoltageButton.Justification.Centered );
   modeButtonPlus.SetAutoRepeat( false );

   modeButtonMinus = new VoltageButton( "ModeButtonMinus", "Mode Button Minus", this );
   AddComponent( modeButtonMinus );
   modeButtonMinus.SetWantsMouseNotifications( true );
   modeButtonMinus.SetPosition( 113, 270 );
   modeButtonMinus.SetSize( 23, 17 );
   modeButtonMinus.SetSkin( "White Organ-Style" );
   modeButtonMinus.ShowOverlay( true );
   modeButtonMinus.SetOverlayText( "◄" );
   modeButtonMinus.SetOverlayTextFont( "Arial Black", 20, false, false );
   modeButtonMinus.SetOverlayTextColor( new Color( 6, 6, 6 ) );
   modeButtonMinus.SetOverlayArea( 0, 0, 0, 0 );
   modeButtonMinus.SetOverlayTextJustification( VoltageButton.Justification.Centered );
   modeButtonMinus.SetAutoRepeat( false );

   udLine8 = new VoltageLine( "udLine8", "udLine8", this );
   AddComponent( udLine8 );
   udLine8.SetWantsMouseNotifications( true );
   udLine8.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine8.SetLineWidth( (float)5 );
   udLine8.SetStartPosition( 25, 69 );
   udLine8.SetEndPosition( 25, 89 );
   udLine8.SetHasArrow( true );
   udLine8.SetArrowWidth( (float)10 );
   udLine8.SetArrowLength( (float)12 );

   udLine9 = new VoltageLine( "udLine9", "udLine9", this );
   AddComponent( udLine9 );
   udLine9.SetWantsMouseNotifications( true );
   udLine9.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine9.SetLineWidth( (float)5 );
   udLine9.SetStartPosition( 67, 69 );
   udLine9.SetEndPosition( 67, 89 );
   udLine9.SetHasArrow( true );
   udLine9.SetArrowWidth( (float)10 );
   udLine9.SetArrowLength( (float)12 );

   udLine10 = new VoltageLine( "udLine10", "udLine10", this );
   AddComponent( udLine10 );
   udLine10.SetWantsMouseNotifications( true );
   udLine10.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine10.SetLineWidth( (float)5 );
   udLine10.SetStartPosition( 107, 69 );
   udLine10.SetEndPosition( 107, 89 );
   udLine10.SetHasArrow( true );
   udLine10.SetArrowWidth( (float)10 );
   udLine10.SetArrowLength( (float)12 );

   udLine11 = new VoltageLine( "udLine11", "udLine11", this );
   AddComponent( udLine11 );
   udLine11.SetWantsMouseNotifications( true );
   udLine11.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine11.SetLineWidth( (float)5 );
   udLine11.SetStartPosition( 147, 69 );
   udLine11.SetEndPosition( 147, 89 );
   udLine11.SetHasArrow( true );
   udLine11.SetArrowWidth( (float)10 );
   udLine11.SetArrowLength( (float)12 );

   udLine17 = new VoltageLine( "udLine17", "udLine17", this );
   AddComponent( udLine17 );
   udLine17.SetWantsMouseNotifications( true );
   udLine17.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine17.SetLineWidth( (float)5 );
   udLine17.SetStartPosition( 67, 109 );
   udLine17.SetEndPosition( 67, 129 );
   udLine17.SetHasArrow( true );
   udLine17.SetArrowWidth( (float)10 );
   udLine17.SetArrowLength( (float)12 );

   udLine18 = new VoltageLine( "udLine18", "udLine18", this );
   AddComponent( udLine18 );
   udLine18.SetWantsMouseNotifications( true );
   udLine18.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine18.SetLineWidth( (float)5 );
   udLine18.SetStartPosition( 107, 109 );
   udLine18.SetEndPosition( 107, 129 );
   udLine18.SetHasArrow( true );
   udLine18.SetArrowWidth( (float)10 );
   udLine18.SetArrowLength( (float)12 );

   udLine19 = new VoltageLine( "udLine19", "udLine19", this );
   AddComponent( udLine19 );
   udLine19.SetWantsMouseNotifications( true );
   udLine19.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine19.SetLineWidth( (float)5 );
   udLine19.SetStartPosition( 147, 109 );
   udLine19.SetEndPosition( 147, 129 );
   udLine19.SetHasArrow( true );
   udLine19.SetArrowWidth( (float)10 );
   udLine19.SetArrowLength( (float)12 );

   udLine20 = new VoltageLine( "udLine20", "udLine20", this );
   AddComponent( udLine20 );
   udLine20.SetWantsMouseNotifications( true );
   udLine20.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine20.SetLineWidth( (float)5 );
   udLine20.SetStartPosition( 187, 109 );
   udLine20.SetEndPosition( 187, 129 );
   udLine20.SetHasArrow( true );
   udLine20.SetArrowWidth( (float)10 );
   udLine20.SetArrowLength( (float)12 );

   udLine21 = new VoltageLine( "udLine21", "udLine21", this );
   AddComponent( udLine21 );
   udLine21.SetWantsMouseNotifications( true );
   udLine21.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine21.SetLineWidth( (float)5 );
   udLine21.SetStartPosition( 227, 108 );
   udLine21.SetEndPosition( 227, 128 );
   udLine21.SetHasArrow( true );
   udLine21.SetArrowWidth( (float)10 );
   udLine21.SetArrowLength( (float)12 );

   udLine22 = new VoltageLine( "udLine22", "udLine22", this );
   AddComponent( udLine22 );
   udLine22.SetWantsMouseNotifications( true );
   udLine22.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine22.SetLineWidth( (float)5 );
   udLine22.SetStartPosition( 267, 109 );
   udLine22.SetEndPosition( 267, 129 );
   udLine22.SetHasArrow( true );
   udLine22.SetArrowWidth( (float)10 );
   udLine22.SetArrowLength( (float)12 );

   udLine23 = new VoltageLine( "udLine23", "udLine23", this );
   AddComponent( udLine23 );
   udLine23.SetWantsMouseNotifications( true );
   udLine23.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine23.SetLineWidth( (float)5 );
   udLine23.SetStartPosition( 307, 109 );
   udLine23.SetEndPosition( 307, 129 );
   udLine23.SetHasArrow( true );
   udLine23.SetArrowWidth( (float)10 );
   udLine23.SetArrowLength( (float)12 );

   udLine25 = new VoltageLine( "udLine25", "udLine25", this );
   AddComponent( udLine25 );
   udLine25.SetWantsMouseNotifications( true );
   udLine25.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine25.SetLineWidth( (float)5 );
   udLine25.SetStartPosition( 67, 149 );
   udLine25.SetEndPosition( 67, 169 );
   udLine25.SetHasArrow( true );
   udLine25.SetArrowWidth( (float)10 );
   udLine25.SetArrowLength( (float)12 );

   udLine26 = new VoltageLine( "udLine26", "udLine26", this );
   AddComponent( udLine26 );
   udLine26.SetWantsMouseNotifications( true );
   udLine26.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine26.SetLineWidth( (float)5 );
   udLine26.SetStartPosition( 107, 149 );
   udLine26.SetEndPosition( 107, 169 );
   udLine26.SetHasArrow( true );
   udLine26.SetArrowWidth( (float)10 );
   udLine26.SetArrowLength( (float)12 );

   udLine27 = new VoltageLine( "udLine27", "udLine27", this );
   AddComponent( udLine27 );
   udLine27.SetWantsMouseNotifications( true );
   udLine27.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine27.SetLineWidth( (float)5 );
   udLine27.SetStartPosition( 147, 149 );
   udLine27.SetEndPosition( 147, 169 );
   udLine27.SetHasArrow( true );
   udLine27.SetArrowWidth( (float)10 );
   udLine27.SetArrowLength( (float)12 );

   udLine29 = new VoltageLine( "udLine29", "udLine29", this );
   AddComponent( udLine29 );
   udLine29.SetWantsMouseNotifications( true );
   udLine29.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine29.SetLineWidth( (float)5 );
   udLine29.SetStartPosition( 227, 147 );
   udLine29.SetEndPosition( 227, 167 );
   udLine29.SetHasArrow( true );
   udLine29.SetArrowWidth( (float)10 );
   udLine29.SetArrowLength( (float)12 );

   udLine30 = new VoltageLine( "udLine30", "udLine30", this );
   AddComponent( udLine30 );
   udLine30.SetWantsMouseNotifications( true );
   udLine30.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine30.SetLineWidth( (float)5 );
   udLine30.SetStartPosition( 267, 149 );
   udLine30.SetEndPosition( 267, 169 );
   udLine30.SetHasArrow( true );
   udLine30.SetArrowWidth( (float)10 );
   udLine30.SetArrowLength( (float)12 );

   udLine31 = new VoltageLine( "udLine31", "udLine31", this );
   AddComponent( udLine31 );
   udLine31.SetWantsMouseNotifications( true );
   udLine31.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine31.SetLineWidth( (float)5 );
   udLine31.SetStartPosition( 307, 149 );
   udLine31.SetEndPosition( 307, 169 );
   udLine31.SetHasArrow( true );
   udLine31.SetArrowWidth( (float)10 );
   udLine31.SetArrowLength( (float)12 );

   textLabelCV4 = new VoltageLabel( "textLabelCV4", "textLabelCV4", this, "Data Entry" );
   AddComponent( textLabelCV4 );
   textLabelCV4.SetWantsMouseNotifications( false );
   textLabelCV4.SetPosition( 184, 241 );
   textLabelCV4.SetSize( 90, 24 );
   textLabelCV4.SetEditable( false, false );
   textLabelCV4.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV4.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV4.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV4.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV4.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV4.SetBorderSize( 1 );
   textLabelCV4.SetMultiLineEdit( false );
   textLabelCV4.SetIsNumberEditor( false );
   textLabelCV4.SetNumberEditorRange( 0, 100 );
   textLabelCV4.SetNumberEditorInterval( 1 );
   textLabelCV4.SetNumberEditorUsesMouseWheel( false );
   textLabelCV4.SetHasCustomTextHoverColor( false );
   textLabelCV4.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV4.SetFont( "Arial Black", 12, false, false );

   textLabelCV3 = new VoltageLabel( "textLabelCV3", "textLabelCV3", this, "Entry Mode" );
   AddComponent( textLabelCV3 );
   textLabelCV3.SetWantsMouseNotifications( false );
   textLabelCV3.SetPosition( 95, 242 );
   textLabelCV3.SetSize( 88, 24 );
   textLabelCV3.SetEditable( false, false );
   textLabelCV3.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV3.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV3.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV3.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV3.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV3.SetBorderSize( 1 );
   textLabelCV3.SetMultiLineEdit( false );
   textLabelCV3.SetIsNumberEditor( false );
   textLabelCV3.SetNumberEditorRange( 0, 100 );
   textLabelCV3.SetNumberEditorInterval( 1 );
   textLabelCV3.SetNumberEditorUsesMouseWheel( false );
   textLabelCV3.SetHasCustomTextHoverColor( false );
   textLabelCV3.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV3.SetFont( "Arial Black", 12, false, false );

   setStartButton = new VoltageButton( "SetStartButton", "Set Start", this );
   AddComponent( setStartButton );
   setStartButton.SetWantsMouseNotifications( true );
   setStartButton.SetPosition( 114, 205 );
   setStartButton.SetSize( 28, 15 );
   setStartButton.SetSkin( "Mini Rectangle Orange" );
   setStartButton.ShowOverlay( false );
   setStartButton.SetOverlayText( "" );
   setStartButton.SetAutoRepeat( false );

   textLabelCV6 = new VoltageLabel( "textLabelCV6", "textLabelCV6", this, "Set Start" );
   AddComponent( textLabelCV6 );
   textLabelCV6.SetWantsMouseNotifications( false );
   textLabelCV6.SetPosition( 94, 221 );
   textLabelCV6.SetSize( 68, 15 );
   textLabelCV6.SetEditable( false, false );
   textLabelCV6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV6.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV6.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV6.SetBorderSize( 1 );
   textLabelCV6.SetMultiLineEdit( false );
   textLabelCV6.SetIsNumberEditor( false );
   textLabelCV6.SetNumberEditorRange( 0, 100 );
   textLabelCV6.SetNumberEditorInterval( 1 );
   textLabelCV6.SetNumberEditorUsesMouseWheel( false );
   textLabelCV6.SetHasCustomTextHoverColor( false );
   textLabelCV6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV6.SetFont( "Arial", 10, false, false );

   sceneButton2 = new VoltageToggle( "toggleButton2", "Scene Button 2", this, false, 1 );
   AddComponent( sceneButton2 );
   sceneButton2.SetWantsMouseNotifications( true );
   sceneButton2.SetPosition( 111, 329 );
   sceneButton2.SetSize( 21, 21 );
   sceneButton2.SetSkin( "Mini Amber" );
   sceneButton2.ShowOverlay( true );
   sceneButton2.SetOverlayText( "2" );
   sceneButton2.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton2.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton2.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton2.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton3 = new VoltageToggle( "toggleButton3", "toggleButton3", this, false, 1 );
   AddComponent( sceneButton3 );
   sceneButton3.SetWantsMouseNotifications( true );
   sceneButton3.SetPosition( 134, 329 );
   sceneButton3.SetSize( 21, 21 );
   sceneButton3.SetSkin( "Mini Amber" );
   sceneButton3.ShowOverlay( true );
   sceneButton3.SetOverlayText( "3" );
   sceneButton3.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton3.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton3.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton3.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton4 = new VoltageToggle( "toggleButton4", "toggleButton4", this, false, 1 );
   AddComponent( sceneButton4 );
   sceneButton4.SetWantsMouseNotifications( true );
   sceneButton4.SetPosition( 157, 329 );
   sceneButton4.SetSize( 21, 21 );
   sceneButton4.SetSkin( "Mini Amber" );
   sceneButton4.ShowOverlay( true );
   sceneButton4.SetOverlayText( "4" );
   sceneButton4.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton4.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton4.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton4.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton5 = new VoltageToggle( "toggleButton5", "toggleButton5", this, false, 1 );
   AddComponent( sceneButton5 );
   sceneButton5.SetWantsMouseNotifications( true );
   sceneButton5.SetPosition( 180, 329 );
   sceneButton5.SetSize( 21, 21 );
   sceneButton5.SetSkin( "Mini Amber" );
   sceneButton5.ShowOverlay( true );
   sceneButton5.SetOverlayText( "5" );
   sceneButton5.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton5.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton5.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton5.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton6 = new VoltageToggle( "toggleButton6", "toggleButton6", this, false, 1 );
   AddComponent( sceneButton6 );
   sceneButton6.SetWantsMouseNotifications( true );
   sceneButton6.SetPosition( 203, 329 );
   sceneButton6.SetSize( 21, 21 );
   sceneButton6.SetSkin( "Mini Amber" );
   sceneButton6.ShowOverlay( true );
   sceneButton6.SetOverlayText( "6" );
   sceneButton6.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton6.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton6.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton6.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton7 = new VoltageToggle( "toggleButton7", "toggleButton7", this, false, 1 );
   AddComponent( sceneButton7 );
   sceneButton7.SetWantsMouseNotifications( true );
   sceneButton7.SetPosition( 226, 329 );
   sceneButton7.SetSize( 21, 21 );
   sceneButton7.SetSkin( "Mini Amber" );
   sceneButton7.ShowOverlay( true );
   sceneButton7.SetOverlayText( "7" );
   sceneButton7.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton7.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton7.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton7.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton8 = new VoltageToggle( "toggleButton8", "toggleButton8", this, false, 1 );
   AddComponent( sceneButton8 );
   sceneButton8.SetWantsMouseNotifications( true );
   sceneButton8.SetPosition( 249, 329 );
   sceneButton8.SetSize( 21, 21 );
   sceneButton8.SetSkin( "Mini Amber" );
   sceneButton8.ShowOverlay( true );
   sceneButton8.SetOverlayText( "8" );
   sceneButton8.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton8.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton8.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton8.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   sceneButton1 = new VoltageToggle( "toggleButton1", "Scene Button 1", this, true, 1 );
   AddComponent( sceneButton1 );
   sceneButton1.SetWantsMouseNotifications( true );
   sceneButton1.SetPosition( 88, 329 );
   sceneButton1.SetSize( 21, 21 );
   sceneButton1.SetSkin( "Mini Amber" );
   sceneButton1.ShowOverlay( true );
   sceneButton1.SetOverlayText( "1" );
   sceneButton1.SetOverlayTextFont( "<Sans-Serif>", 14, false, false );
   sceneButton1.SetOverlayTextColor( new Color( 248, 248, 250 ) );
   sceneButton1.SetOverlayArea( 0, 0, 0, 0 );
   sceneButton1.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   duLine31 = new VoltageLine( "duLine31", "duLine31", this );
   AddComponent( duLine31 );
   duLine31.SetWantsMouseNotifications( true );
   duLine31.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine31.SetLineWidth( (float)5 );
   duLine31.SetStartPosition( 298, 169 );
   duLine31.SetEndPosition( 298, 149 );
   duLine31.SetHasArrow( true );
   duLine31.SetArrowWidth( (float)10 );
   duLine31.SetArrowLength( (float)12 );

   duLine30 = new VoltageLine( "duLine30", "duLine30", this );
   AddComponent( duLine30 );
   duLine30.SetWantsMouseNotifications( true );
   duLine30.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine30.SetLineWidth( (float)5 );
   duLine30.SetStartPosition( 257, 169 );
   duLine30.SetEndPosition( 257, 149 );
   duLine30.SetHasArrow( true );
   duLine30.SetArrowWidth( (float)10 );
   duLine30.SetArrowLength( (float)12 );

   duLine29 = new VoltageLine( "duLine29", "duLine29", this );
   AddComponent( duLine29 );
   duLine29.SetWantsMouseNotifications( true );
   duLine29.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine29.SetLineWidth( (float)5 );
   duLine29.SetStartPosition( 217, 169 );
   duLine29.SetEndPosition( 217, 149 );
   duLine29.SetHasArrow( true );
   duLine29.SetArrowWidth( (float)10 );
   duLine29.SetArrowLength( (float)12 );

   duLine28 = new VoltageLine( "duLine28", "duLine28", this );
   AddComponent( duLine28 );
   duLine28.SetWantsMouseNotifications( true );
   duLine28.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine28.SetLineWidth( (float)5 );
   duLine28.SetStartPosition( 177, 169 );
   duLine28.SetEndPosition( 177, 149 );
   duLine28.SetHasArrow( true );
   duLine28.SetArrowWidth( (float)10 );
   duLine28.SetArrowLength( (float)12 );

   duLine27 = new VoltageLine( "duLine27", "duLine27", this );
   AddComponent( duLine27 );
   duLine27.SetWantsMouseNotifications( true );
   duLine27.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine27.SetLineWidth( (float)5 );
   duLine27.SetStartPosition( 137, 169 );
   duLine27.SetEndPosition( 137, 149 );
   duLine27.SetHasArrow( true );
   duLine27.SetArrowWidth( (float)10 );
   duLine27.SetArrowLength( (float)12 );

   duLine26 = new VoltageLine( "duLine26", "duLine26", this );
   AddComponent( duLine26 );
   duLine26.SetWantsMouseNotifications( true );
   duLine26.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine26.SetLineWidth( (float)5 );
   duLine26.SetStartPosition( 97, 169 );
   duLine26.SetEndPosition( 97, 149 );
   duLine26.SetHasArrow( true );
   duLine26.SetArrowWidth( (float)10 );
   duLine26.SetArrowLength( (float)12 );

   duLine25 = new VoltageLine( "duLine25", "duLine25", this );
   AddComponent( duLine25 );
   duLine25.SetWantsMouseNotifications( true );
   duLine25.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine25.SetLineWidth( (float)5 );
   duLine25.SetStartPosition( 57, 169 );
   duLine25.SetEndPosition( 57, 149 );
   duLine25.SetHasArrow( true );
   duLine25.SetArrowWidth( (float)10 );
   duLine25.SetArrowLength( (float)12 );

   duLine24 = new VoltageLine( "duLine24", "duLine24", this );
   AddComponent( duLine24 );
   duLine24.SetWantsMouseNotifications( true );
   duLine24.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine24.SetLineWidth( (float)5 );
   duLine24.SetStartPosition( 17, 169 );
   duLine24.SetEndPosition( 17, 149 );
   duLine24.SetHasArrow( true );
   duLine24.SetArrowWidth( (float)10 );
   duLine24.SetArrowLength( (float)12 );

   duLine16 = new VoltageLine( "duLine16", "duLine16", this );
   AddComponent( duLine16 );
   duLine16.SetWantsMouseNotifications( true );
   duLine16.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine16.SetLineWidth( (float)5 );
   duLine16.SetStartPosition( 17, 129 );
   duLine16.SetEndPosition( 17, 109 );
   duLine16.SetHasArrow( true );
   duLine16.SetArrowWidth( (float)10 );
   duLine16.SetArrowLength( (float)12 );

   duLine17 = new VoltageLine( "duLine17", "duLine17", this );
   AddComponent( duLine17 );
   duLine17.SetWantsMouseNotifications( true );
   duLine17.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine17.SetLineWidth( (float)5 );
   duLine17.SetStartPosition( 57, 129 );
   duLine17.SetEndPosition( 57, 109 );
   duLine17.SetHasArrow( true );
   duLine17.SetArrowWidth( (float)10 );
   duLine17.SetArrowLength( (float)12 );

   duLine18 = new VoltageLine( "duLine18", "duLine18", this );
   AddComponent( duLine18 );
   duLine18.SetWantsMouseNotifications( true );
   duLine18.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine18.SetLineWidth( (float)5 );
   duLine18.SetStartPosition( 97, 129 );
   duLine18.SetEndPosition( 97, 109 );
   duLine18.SetHasArrow( true );
   duLine18.SetArrowWidth( (float)10 );
   duLine18.SetArrowLength( (float)12 );

   duLine19 = new VoltageLine( "duLine19", "duLine19", this );
   AddComponent( duLine19 );
   duLine19.SetWantsMouseNotifications( true );
   duLine19.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine19.SetLineWidth( (float)5 );
   duLine19.SetStartPosition( 137, 129 );
   duLine19.SetEndPosition( 137, 109 );
   duLine19.SetHasArrow( true );
   duLine19.SetArrowWidth( (float)10 );
   duLine19.SetArrowLength( (float)12 );

   duLine20 = new VoltageLine( "duLine20", "duLine20", this );
   AddComponent( duLine20 );
   duLine20.SetWantsMouseNotifications( true );
   duLine20.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine20.SetLineWidth( (float)5 );
   duLine20.SetStartPosition( 177, 129 );
   duLine20.SetEndPosition( 177, 109 );
   duLine20.SetHasArrow( true );
   duLine20.SetArrowWidth( (float)10 );
   duLine20.SetArrowLength( (float)12 );

   duLine22 = new VoltageLine( "duLine22", "duLine22", this );
   AddComponent( duLine22 );
   duLine22.SetWantsMouseNotifications( true );
   duLine22.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine22.SetLineWidth( (float)5 );
   duLine22.SetStartPosition( 257, 129 );
   duLine22.SetEndPosition( 257, 109 );
   duLine22.SetHasArrow( true );
   duLine22.SetArrowWidth( (float)10 );
   duLine22.SetArrowLength( (float)12 );

   duLine23 = new VoltageLine( "duLine23", "duLine23", this );
   AddComponent( duLine23 );
   duLine23.SetWantsMouseNotifications( true );
   duLine23.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine23.SetLineWidth( (float)5 );
   duLine23.SetStartPosition( 297, 129 );
   duLine23.SetEndPosition( 297, 109 );
   duLine23.SetHasArrow( true );
   duLine23.SetArrowWidth( (float)10 );
   duLine23.SetArrowLength( (float)12 );

   sceneMarker2 = new VoltageRectangle( "rectangle10", "Scene Marker 2", this );
   AddComponent( sceneMarker2 );
   sceneMarker2.SetWantsMouseNotifications( false );
   sceneMarker2.SetPosition( 110, 328 );
   sceneMarker2.SetSize( 23, 23 );
   sceneMarker2.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker2.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker2.SetBorderSize( 1 );
   sceneMarker2.SetCornerSize( 0 );

   sceneMarker3 = new VoltageRectangle( "rectangle11", "Scene Marker 3", this );
   AddComponent( sceneMarker3 );
   sceneMarker3.SetWantsMouseNotifications( false );
   sceneMarker3.SetPosition( 133, 328 );
   sceneMarker3.SetSize( 23, 23 );
   sceneMarker3.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker3.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker3.SetBorderSize( 1 );
   sceneMarker3.SetCornerSize( 0 );

   sceneMarker4 = new VoltageRectangle( "rectangle12", "Scene Marker 4", this );
   AddComponent( sceneMarker4 );
   sceneMarker4.SetWantsMouseNotifications( false );
   sceneMarker4.SetPosition( 156, 328 );
   sceneMarker4.SetSize( 23, 23 );
   sceneMarker4.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker4.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker4.SetBorderSize( 1 );
   sceneMarker4.SetCornerSize( 0 );

   sceneMarker5 = new VoltageRectangle( "rectangle13", "Scene Marker 5", this );
   AddComponent( sceneMarker5 );
   sceneMarker5.SetWantsMouseNotifications( false );
   sceneMarker5.SetPosition( 179, 328 );
   sceneMarker5.SetSize( 23, 23 );
   sceneMarker5.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker5.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker5.SetBorderSize( 1 );
   sceneMarker5.SetCornerSize( 0 );

   sceneMarker6 = new VoltageRectangle( "rectangle14", "Scene Marker 6", this );
   AddComponent( sceneMarker6 );
   sceneMarker6.SetWantsMouseNotifications( false );
   sceneMarker6.SetPosition( 202, 328 );
   sceneMarker6.SetSize( 23, 23 );
   sceneMarker6.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker6.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker6.SetBorderSize( 1 );
   sceneMarker6.SetCornerSize( 0 );

   sceneMarker7 = new VoltageRectangle( "rectangle15", "Scene Marker 7", this );
   AddComponent( sceneMarker7 );
   sceneMarker7.SetWantsMouseNotifications( false );
   sceneMarker7.SetPosition( 225, 328 );
   sceneMarker7.SetSize( 23, 23 );
   sceneMarker7.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker7.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker7.SetBorderSize( 1 );
   sceneMarker7.SetCornerSize( 0 );

   sceneMarker8 = new VoltageRectangle( "rectangle16", "Scene Marker 8", this );
   AddComponent( sceneMarker8 );
   sceneMarker8.SetWantsMouseNotifications( false );
   sceneMarker8.SetPosition( 248, 328 );
   sceneMarker8.SetSize( 23, 23 );
   sceneMarker8.SetRectangleColor( new Color( 165, 165, 165, 0 ) );
   sceneMarker8.SetBorderColor( new Color( 244, 52, 14, 0 ) );
   sceneMarker8.SetBorderSize( 1 );
   sceneMarker8.SetCornerSize( 0 );
}

void InitializeControls2()
{

   duLine15 = new VoltageLine( "duLine15", "duLine15", this );
   AddComponent( duLine15 );
   duLine15.SetWantsMouseNotifications( true );
   duLine15.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine15.SetLineWidth( (float)5 );
   duLine15.SetStartPosition( 297, 89 );
   duLine15.SetEndPosition( 297, 69 );
   duLine15.SetHasArrow( true );
   duLine15.SetArrowWidth( (float)10 );
   duLine15.SetArrowLength( (float)12 );

   duLine14 = new VoltageLine( "duLine14", "duLine14", this );
   AddComponent( duLine14 );
   duLine14.SetWantsMouseNotifications( true );
   duLine14.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine14.SetLineWidth( (float)5 );
   duLine14.SetStartPosition( 257, 89 );
   duLine14.SetEndPosition( 257, 69 );
   duLine14.SetHasArrow( true );
   duLine14.SetArrowWidth( (float)10 );
   duLine14.SetArrowLength( (float)12 );

   duLine21 = new VoltageLine( "duLine21", "duLine21", this );
   AddComponent( duLine21 );
   duLine21.SetWantsMouseNotifications( true );
   duLine21.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine21.SetLineWidth( (float)5 );
   duLine21.SetStartPosition( 217, 129 );
   duLine21.SetEndPosition( 217, 109 );
   duLine21.SetHasArrow( true );
   duLine21.SetArrowWidth( (float)10 );
   duLine21.SetArrowLength( (float)12 );

   rectangle10 = new VoltageRectangle( "rectangle18", "rectangle10", this );
   AddComponent( rectangle10 );
   rectangle10.SetWantsMouseNotifications( false );
   rectangle10.SetPosition( 334, 11 );
   rectangle10.SetSize( 34, 182 );
   rectangle10.SetRectangleColor( new Color( 59, 68, 97, 192 ) );
   rectangle10.SetBorderColor( new Color( 255, 255, 255, 80 ) );
   rectangle10.SetBorderSize( 1 );
   rectangle10.SetCornerSize( 0 );

   textLabel9 = new VoltageLabel( "textLabel9", "textLabel9", this, "J" );
   AddComponent( textLabel9 );
   textLabel9.SetWantsMouseNotifications( false );
   textLabel9.SetPosition( 334, 15 );
   textLabel9.SetSize( 34, 25 );
   textLabel9.SetEditable( false, false );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel9.SetColor( new Color( 188, 230, 224, 255 ) );
   textLabel9.SetBkColor( new Color( 66, 59, 180, 15 ) );
   textLabel9.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel9.SetBorderSize( 1 );
   textLabel9.SetMultiLineEdit( false );
   textLabel9.SetIsNumberEditor( false );
   textLabel9.SetNumberEditorRange( 0, 100 );
   textLabel9.SetNumberEditorInterval( 1 );
   textLabel9.SetNumberEditorUsesMouseWheel( false );
   textLabel9.SetHasCustomTextHoverColor( false );
   textLabel9.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel9.SetFont( "Georgia", 20, false, false );

   textLabel10 = new VoltageLabel( "textLabel10", "textLabel10", this, "u" );
   AddComponent( textLabel10 );
   textLabel10.SetWantsMouseNotifications( false );
   textLabel10.SetPosition( 354, 34 );
   textLabel10.SetSize( 10, 25 );
   textLabel10.SetEditable( false, false );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel10.SetColor( new Color( 205, 127, 33, 255 ) );
   textLabel10.SetBkColor( new Color( 66, 59, 180, 15 ) );
   textLabel10.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel10.SetBorderSize( 1 );
   textLabel10.SetMultiLineEdit( false );
   textLabel10.SetIsNumberEditor( false );
   textLabel10.SetNumberEditorRange( 0, 100 );
   textLabel10.SetNumberEditorInterval( 1 );
   textLabel10.SetNumberEditorUsesMouseWheel( false );
   textLabel10.SetHasCustomTextHoverColor( false );
   textLabel10.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel10.SetFont( "Georgia", 20, false, false );

   textLabel11 = new VoltageLabel( "textLabel11", "textLabel11", this, "g" );
   AddComponent( textLabel11 );
   textLabel11.SetWantsMouseNotifications( false );
   textLabel11.SetPosition( 334, 52 );
   textLabel11.SetSize( 34, 25 );
   textLabel11.SetEditable( false, false );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel11.SetColor( new Color( 171, 107, 145, 255 ) );
   textLabel11.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel11.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel11.SetBorderSize( 1 );
   textLabel11.SetMultiLineEdit( false );
   textLabel11.SetIsNumberEditor( false );
   textLabel11.SetNumberEditorRange( 0, 100 );
   textLabel11.SetNumberEditorInterval( 1 );
   textLabel11.SetNumberEditorUsesMouseWheel( false );
   textLabel11.SetHasCustomTextHoverColor( false );
   textLabel11.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel11.SetFont( "Georgia", 20, false, false );

   textLabel12 = new VoltageLabel( "textLabel12", "textLabel12", this, "g" );
   AddComponent( textLabel12 );
   textLabel12.SetWantsMouseNotifications( false );
   textLabel12.SetPosition( 337, 73 );
   textLabel12.SetSize( 12, 25 );
   textLabel12.SetEditable( false, false );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel12.SetColor( new Color( 210, 185, 106, 255 ) );
   textLabel12.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel12.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel12.SetBorderSize( 1 );
   textLabel12.SetMultiLineEdit( false );
   textLabel12.SetIsNumberEditor( false );
   textLabel12.SetNumberEditorRange( 0, 100 );
   textLabel12.SetNumberEditorInterval( 1 );
   textLabel12.SetNumberEditorUsesMouseWheel( false );
   textLabel12.SetHasCustomTextHoverColor( false );
   textLabel12.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel12.SetFont( "Georgia", 20, false, false );

   textLabel13 = new VoltageLabel( "textLabel13", "textLabel13", this, "l" );
   AddComponent( textLabel13 );
   textLabel13.SetWantsMouseNotifications( false );
   textLabel13.SetPosition( 334, 99 );
   textLabel13.SetSize( 34, 25 );
   textLabel13.SetEditable( false, false );
   textLabel13.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel13.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel13.SetColor( new Color( 133, 180, 122, 255 ) );
   textLabel13.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel13.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel13.SetBorderSize( 1 );
   textLabel13.SetMultiLineEdit( false );
   textLabel13.SetIsNumberEditor( false );
   textLabel13.SetNumberEditorRange( 0, 100 );
   textLabel13.SetNumberEditorInterval( 1 );
   textLabel13.SetNumberEditorUsesMouseWheel( false );
   textLabel13.SetHasCustomTextHoverColor( false );
   textLabel13.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel13.SetFont( "Georgia", 20, false, false );

   textLabel14 = new VoltageLabel( "textLabel14", "textLabel14", this, "e" );
   AddComponent( textLabel14 );
   textLabel14.SetWantsMouseNotifications( false );
   textLabel14.SetPosition( 354, 117 );
   textLabel14.SetSize( 12, 25 );
   textLabel14.SetEditable( false, false );
   textLabel14.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel14.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel14.SetColor( new Color( 233, 160, 151, 255 ) );
   textLabel14.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel14.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel14.SetBorderSize( 1 );
   textLabel14.SetMultiLineEdit( false );
   textLabel14.SetIsNumberEditor( false );
   textLabel14.SetNumberEditorRange( 0, 100 );
   textLabel14.SetNumberEditorInterval( 1 );
   textLabel14.SetNumberEditorUsesMouseWheel( false );
   textLabel14.SetHasCustomTextHoverColor( false );
   textLabel14.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel14.SetFont( "Georgia", 20, false, false );

   textLabel16 = new VoltageLabel( "textLabel16", "textLabel16", this, "II" );
   AddComponent( textLabel16 );
   textLabel16.SetWantsMouseNotifications( false );
   textLabel16.SetPosition( 334, 164 );
   textLabel16.SetSize( 34, 22 );
   textLabel16.SetEditable( false, false );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel16.SetColor( new Color( 225, 215, 241, 141 ) );
   textLabel16.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel16.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel16.SetBorderSize( 1 );
   textLabel16.SetMultiLineEdit( true );
   textLabel16.SetIsNumberEditor( false );
   textLabel16.SetNumberEditorRange( 0, 100 );
   textLabel16.SetNumberEditorInterval( 1 );
   textLabel16.SetNumberEditorUsesMouseWheel( false );
   textLabel16.SetHasCustomTextHoverColor( false );
   textLabel16.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel16.SetFont( "Times New Roman", 20, false, false );

   textLabel15 = new VoltageLabel( "textLabel15", "textLabel15", this, "r" );
   AddComponent( textLabel15 );
   textLabel15.SetWantsMouseNotifications( false );
   textLabel15.SetPosition( 334, 137 );
   textLabel15.SetSize( 34, 25 );
   textLabel15.SetEditable( false, false );
   textLabel15.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel15.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel15.SetColor( new Color( 168, 221, 176, 255 ) );
   textLabel15.SetBkColor( new Color( 97, 47, 64, 7 ) );
   textLabel15.SetBorderColor( new Color( 215, 9, 9, 15 ) );
   textLabel15.SetBorderSize( 1 );
   textLabel15.SetMultiLineEdit( false );
   textLabel15.SetIsNumberEditor( false );
   textLabel15.SetNumberEditorRange( 0, 100 );
   textLabel15.SetNumberEditorInterval( 1 );
   textLabel15.SetNumberEditorUsesMouseWheel( false );
   textLabel15.SetHasCustomTextHoverColor( false );
   textLabel15.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel15.SetFont( "Georgia", 20, false, false );

   rectangle11 = new VoltageRectangle( "rectangle21", "rectangle11", this );
   AddComponent( rectangle11 );
   rectangle11.SetWantsMouseNotifications( false );
   rectangle11.SetPosition( 164, 199 );
   rectangle11.SetSize( 110, 40 );
   rectangle11.SetRectangleColor( new Color( 59, 68, 97, 192 ) );
   rectangle11.SetBorderColor( new Color( 255, 255, 255, 119 ) );
   rectangle11.SetBorderSize( 1 );
   rectangle11.SetCornerSize( 0 );

   textLabelCV10 = new VoltageLabel( "textLabelCV10", "textLabelCV10", this, "Stop" );
   AddComponent( textLabelCV10 );
   textLabelCV10.SetWantsMouseNotifications( false );
   textLabelCV10.SetPosition( 169, 206 );
   textLabelCV10.SetSize( 32, 25 );
   textLabelCV10.SetEditable( false, false );
   textLabelCV10.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV10.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV10.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV10.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV10.SetBorderColor( new Color( 127, 127, 127, 255 ) );
   textLabelCV10.SetBorderSize( 1 );
   textLabelCV10.SetMultiLineEdit( false );
   textLabelCV10.SetIsNumberEditor( false );
   textLabelCV10.SetNumberEditorRange( 0, 100 );
   textLabelCV10.SetNumberEditorInterval( 1 );
   textLabelCV10.SetNumberEditorUsesMouseWheel( false );
   textLabelCV10.SetHasCustomTextHoverColor( false );
   textLabelCV10.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV10.SetFont( "Arial", 10, false, false );

   aporiaSwitch = new VoltageSwitch( "aporiaSwitch", "Aporia Switch", this, 0 );
   AddComponent( aporiaSwitch );
   aporiaSwitch.SetWantsMouseNotifications( false );
   aporiaSwitch.SetPosition( 203, 201 );
   aporiaSwitch.SetSize( 35, 35 );
   aporiaSwitch.SetSkin( "2-State Silver Horizontal" );

   textLabelCV11 = new VoltageLabel( "textLabelCV11", "textLabelCV11", this, "Loop" );
   AddComponent( textLabelCV11 );
   textLabelCV11.SetWantsMouseNotifications( false );
   textLabelCV11.SetPosition( 239, 206 );
   textLabelCV11.SetSize( 30, 25 );
   textLabelCV11.SetEditable( false, false );
   textLabelCV11.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV11.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV11.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV11.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV11.SetBorderColor( new Color( 127, 127, 127, 255 ) );
   textLabelCV11.SetBorderSize( 1 );
   textLabelCV11.SetMultiLineEdit( false );
   textLabelCV11.SetIsNumberEditor( false );
   textLabelCV11.SetNumberEditorRange( 0, 100 );
   textLabelCV11.SetNumberEditorInterval( 1 );
   textLabelCV11.SetNumberEditorUsesMouseWheel( false );
   textLabelCV11.SetHasCustomTextHoverColor( false );
   textLabelCV11.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV11.SetFont( "Arial", 10, false, false );

   menuLabel = new VoltageLabel( "MenuLabel", "Menu Label", this, "Menu" );
   AddComponent( menuLabel );
   menuLabel.SetWantsMouseNotifications( true );
   menuLabel.SetPosition( 14, 206 );
   menuLabel.SetSize( 70, 34 );
   menuLabel.SetEditable( false, false );
   menuLabel.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   menuLabel.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   menuLabel.SetColor( new Color( 228, 221, 221, 255 ) );
   menuLabel.SetBkColor( new Color( 123, 94, 136, 244 ) );
   menuLabel.SetBorderColor( new Color( 255, 255, 255, 121 ) );
   menuLabel.SetBorderSize( 2 );
   menuLabel.SetMultiLineEdit( false );
   menuLabel.SetIsNumberEditor( false );
   menuLabel.SetNumberEditorRange( 0, 100 );
   menuLabel.SetNumberEditorInterval( 1 );
   menuLabel.SetNumberEditorUsesMouseWheel( false );
   menuLabel.SetHasCustomTextHoverColor( false );
   menuLabel.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   menuLabel.SetFont( "<Sans-Serif>", 14, false, false );

   rectangle12 = new VoltageRectangle( "rectangle22", "rectangle12", this );
   AddComponent( rectangle12 );
   rectangle12.SetWantsMouseNotifications( false );
   rectangle12.SetPosition( 277, 200 );
   rectangle12.SetSize( 94, 63 );
   rectangle12.SetRectangleColor( new Color( 148, 125, 165, 255 ) );
   rectangle12.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle12.SetBorderSize( 0 );
   rectangle12.SetCornerSize( 0 );

   midiInputJack = new VoltageMidiJack( "midiInputJack", "midiInputJack", this, JackType.JackType_MidiInput );
   AddComponent( midiInputJack );
   midiInputJack.SetWantsMouseNotifications( false );
   midiInputJack.SetPosition( 313, 203 );
   midiInputJack.SetSize( 57, 57 );
   midiInputJack.SetSkin( "MIDI Jack" );

   dataDisplay = new VoltageLabel( "DataDisplay", "Data Display", this, "Value" );
   AddComponent( dataDisplay );
   dataDisplay.SetWantsMouseNotifications( false );
   dataDisplay.SetPosition( 184, 289 );
   dataDisplay.SetSize( 90, 27 );
   dataDisplay.SetEditable( false, false );
   dataDisplay.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   dataDisplay.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   dataDisplay.SetColor( new Color( 212, 180, 180, 255 ) );
   dataDisplay.SetBkColor( new Color( 65, 65, 65, 0 ) );
   dataDisplay.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   dataDisplay.SetBorderSize( 1 );
   dataDisplay.SetMultiLineEdit( false );
   dataDisplay.SetIsNumberEditor( false );
   dataDisplay.SetNumberEditorRange( 0, 100 );
   dataDisplay.SetNumberEditorInterval( 1 );
   dataDisplay.SetNumberEditorUsesMouseWheel( false );
   dataDisplay.SetHasCustomTextHoverColor( false );
   dataDisplay.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   dataDisplay.SetFont( "Trebuchet", 14, false, false );

   modeDisplay = new VoltageLabel( "ModeDisplay", "Mode Display", this, "Mode" );
   AddComponent( modeDisplay );
   modeDisplay.SetWantsMouseNotifications( false );
   modeDisplay.SetPosition( 94, 289 );
   modeDisplay.SetSize( 88, 27 );
   modeDisplay.SetEditable( false, false );
   modeDisplay.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   modeDisplay.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   modeDisplay.SetColor( new Color( 212, 180, 180, 255 ) );
   modeDisplay.SetBkColor( new Color( 65, 65, 65, 0 ) );
   modeDisplay.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   modeDisplay.SetBorderSize( 1 );
   modeDisplay.SetMultiLineEdit( false );
   modeDisplay.SetIsNumberEditor( false );
   modeDisplay.SetNumberEditorRange( 0, 100 );
   modeDisplay.SetNumberEditorInterval( 1 );
   modeDisplay.SetNumberEditorUsesMouseWheel( false );
   modeDisplay.SetHasCustomTextHoverColor( false );
   modeDisplay.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   modeDisplay.SetFont( "Trebuchet", 14, false, false );

   outputJack1 = new VoltageAudioJack( "outputJack1", "outputJack1", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack1 );
   outputJack1.SetWantsMouseNotifications( false );
   outputJack1.SetPosition( 337, 271 );
   outputJack1.SetSize( 25, 25 );
   outputJack1.SetSkin( "Jack Round Orange Ring" );

   outputJack2 = new VoltageAudioJack( "outputJack2", "outputJack2", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack2 );
   outputJack2.SetWantsMouseNotifications( false );
   outputJack2.SetPosition( 337, 301 );
   outputJack2.SetSize( 25, 25 );
   outputJack2.SetSkin( "Jack Round Orange Ring" );

   outputJack3 = new VoltageAudioJack( "outputJack3", "outputJack3", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack3 );
   outputJack3.SetWantsMouseNotifications( false );
   outputJack3.SetPosition( 337, 331 );
   outputJack3.SetSize( 25, 25 );
   outputJack3.SetSkin( "Jack Round Orange Ring" );

   textLabelCV7 = new VoltageLabel( "textLabelCV7", "textLabelCV7", this, "Pitch Out" );
   AddComponent( textLabelCV7 );
   textLabelCV7.SetWantsMouseNotifications( false );
   textLabelCV7.SetPosition( 277, 271 );
   textLabelCV7.SetSize( 60, 25 );
   textLabelCV7.SetEditable( false, false );
   textLabelCV7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV7.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV7.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV7.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV7.SetBorderSize( 1 );
   textLabelCV7.SetMultiLineEdit( false );
   textLabelCV7.SetIsNumberEditor( false );
   textLabelCV7.SetNumberEditorRange( 0, 100 );
   textLabelCV7.SetNumberEditorInterval( 1 );
   textLabelCV7.SetNumberEditorUsesMouseWheel( false );
   textLabelCV7.SetHasCustomTextHoverColor( false );
   textLabelCV7.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV7.SetFont( "Arial", 10, false, false );

   textLabelCV2 = new VoltageLabel( "textLabelCV2", "textLabelCV2", this, "CV2 Out" );
   AddComponent( textLabelCV2 );
   textLabelCV2.SetWantsMouseNotifications( false );
   textLabelCV2.SetPosition( 277, 301 );
   textLabelCV2.SetSize( 60, 25 );
   textLabelCV2.SetEditable( false, false );
   textLabelCV2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV2.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV2.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV2.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV2.SetBorderSize( 1 );
   textLabelCV2.SetMultiLineEdit( false );
   textLabelCV2.SetIsNumberEditor( false );
   textLabelCV2.SetNumberEditorRange( 0, 100 );
   textLabelCV2.SetNumberEditorInterval( 1 );
   textLabelCV2.SetNumberEditorUsesMouseWheel( false );
   textLabelCV2.SetHasCustomTextHoverColor( false );
   textLabelCV2.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV2.SetFont( "Arial", 10, false, false );

   textLabelCV5 = new VoltageLabel( "textLabelCV5", "textLabelCV5", this, "Trigger Out" );
   AddComponent( textLabelCV5 );
   textLabelCV5.SetWantsMouseNotifications( false );
   textLabelCV5.SetPosition( 277, 331 );
   textLabelCV5.SetSize( 60, 25 );
   textLabelCV5.SetEditable( false, false );
   textLabelCV5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelCV5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelCV5.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelCV5.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelCV5.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelCV5.SetBorderSize( 1 );
   textLabelCV5.SetMultiLineEdit( false );
   textLabelCV5.SetIsNumberEditor( false );
   textLabelCV5.SetNumberEditorRange( 0, 100 );
   textLabelCV5.SetNumberEditorInterval( 1 );
   textLabelCV5.SetNumberEditorUsesMouseWheel( false );
   textLabelCV5.SetHasCustomTextHoverColor( false );
   textLabelCV5.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelCV5.SetFont( "Arial", 10, false, false );

   sceneSelectJack = new VoltageAudioJack( "SceneSelect", "Scene Select", this, JackType.JackType_AudioInput );
   AddComponent( sceneSelectJack );
   sceneSelectJack.SetWantsMouseNotifications( false );
   sceneSelectJack.SetPosition( 15, 327 );
   sceneSelectJack.SetSize( 25, 25 );
   sceneSelectJack.SetSkin( "Jack Round Mint Ring" );

   textLabelClock = new VoltageLabel( "textLabelClock", "textLabelClock", this, "Clock" );
   AddComponent( textLabelClock );
   textLabelClock.SetWantsMouseNotifications( false );
   textLabelClock.SetPosition( 13, 271 );
   textLabelClock.SetSize( 31, 20 );
   textLabelClock.SetEditable( false, false );
   textLabelClock.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelClock.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelClock.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelClock.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelClock.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelClock.SetBorderSize( 1 );
   textLabelClock.SetMultiLineEdit( false );
   textLabelClock.SetIsNumberEditor( false );
   textLabelClock.SetNumberEditorRange( 0, 100 );
   textLabelClock.SetNumberEditorInterval( 1 );
   textLabelClock.SetNumberEditorUsesMouseWheel( false );
   textLabelClock.SetHasCustomTextHoverColor( false );
   textLabelClock.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelClock.SetFont( "Arial", 10, false, false );

   textLabelClock_1 = new VoltageLabel( "textLabelClock_1", "textLabelClock_1", this, "Reset" );
   AddComponent( textLabelClock_1 );
   textLabelClock_1.SetWantsMouseNotifications( false );
   textLabelClock_1.SetPosition( 54, 271 );
   textLabelClock_1.SetSize( 31, 20 );
   textLabelClock_1.SetEditable( false, false );
   textLabelClock_1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelClock_1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelClock_1.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelClock_1.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelClock_1.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelClock_1.SetBorderSize( 1 );
   textLabelClock_1.SetMultiLineEdit( false );
   textLabelClock_1.SetIsNumberEditor( false );
   textLabelClock_1.SetNumberEditorRange( 0, 100 );
   textLabelClock_1.SetNumberEditorInterval( 1 );
   textLabelClock_1.SetNumberEditorUsesMouseWheel( false );
   textLabelClock_1.SetHasCustomTextHoverColor( false );
   textLabelClock_1.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelClock_1.SetFont( "Arial", 10, false, false );

   resetButton = new VoltageButton( "ResetButton", "Reset Button", this );
   AddComponent( resetButton );
   resetButton.SetWantsMouseNotifications( true );
   resetButton.SetPosition( 55, 295 );
   resetButton.SetSize( 29, 15 );
   resetButton.SetSkin( "Mini Rectangle Orange" );
   resetButton.ShowOverlay( false );
   resetButton.SetOverlayText( "" );
   resetButton.SetAutoRepeat( false );

   inClockLED = new VoltageLED( "In Clock LED", "In Clock LED", this );
   AddComponent( inClockLED );
   inClockLED.SetWantsMouseNotifications( false );
   inClockLED.SetPosition( 23, 296 );
   inClockLED.SetSize( 12, 12 );
   inClockLED.SetSkin( "Red" );

   textLabelClock_2 = new VoltageLabel( "textLabelClock_2", "textLabelClock_2", this, "Scene Select" );
   AddComponent( textLabelClock_2 );
   textLabelClock_2.SetWantsMouseNotifications( false );
   textLabelClock_2.SetPosition( 40, 323 );
   textLabelClock_2.SetSize( 46, 31 );
   textLabelClock_2.SetEditable( false, false );
   textLabelClock_2.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabelClock_2.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabelClock_2.SetColor( new Color( 255, 255, 255, 255 ) );
   textLabelClock_2.SetBkColor( new Color( 65, 65, 65, 0 ) );
   textLabelClock_2.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabelClock_2.SetBorderSize( 1 );
   textLabelClock_2.SetMultiLineEdit( true );
   textLabelClock_2.SetIsNumberEditor( false );
   textLabelClock_2.SetNumberEditorRange( 0, 100 );
   textLabelClock_2.SetNumberEditorInterval( 1 );
   textLabelClock_2.SetNumberEditorUsesMouseWheel( false );
   textLabelClock_2.SetHasCustomTextHoverColor( false );
   textLabelClock_2.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabelClock_2.SetFont( "Arial", 10, false, false );

   clockJack = new VoltageAudioJack( "Clock Jack", "Clock Jack", this, JackType.JackType_AudioInput );
   AddComponent( clockJack );
   clockJack.SetWantsMouseNotifications( false );
   clockJack.SetPosition( 16, 246 );
   clockJack.SetSize( 25, 25 );
   clockJack.SetSkin( "Jack Round Mint Ring" );

   resetJack = new VoltageAudioJack( "ResetJack", "Reset Jack", this, JackType.JackType_AudioInput );
   AddComponent( resetJack );
   resetJack.SetWantsMouseNotifications( false );
   resetJack.SetPosition( 57, 246 );
   resetJack.SetSize( 25, 25 );
   resetJack.SetSkin( "Jack Round Mint Ring" );

   dataKnob = new VoltageKnob( "DataKnob", "Data Entry", this, 0.0, 1.0, 0.5 );
   AddComponent( dataKnob );
   dataKnob.SetWantsMouseNotifications( false );
   dataKnob.SetPosition( 216, 266 );
   dataKnob.SetSize( 26, 26 );
   dataKnob.SetSkin( "303 Small" );
   dataKnob.SetRange( 0.0, 1.0, 0.5, false, 0 );
   dataKnob.SetKnobParams( 215, 145 );
   dataKnob.DisplayValueInPercent( false );
   dataKnob.SetKnobAdjustsRing( true );

   udLine15 = new VoltageLine( "udLine15", "udLine15", this );
   AddComponent( udLine15 );
   udLine15.SetWantsMouseNotifications( true );
   udLine15.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine15.SetLineWidth( (float)5 );
   udLine15.SetStartPosition( 307, 69 );
   udLine15.SetEndPosition( 307, 89 );
   udLine15.SetHasArrow( true );
   udLine15.SetArrowWidth( (float)10 );
   udLine15.SetArrowLength( (float)12 );

   udLine14 = new VoltageLine( "udLine14", "udLine14", this );
   AddComponent( udLine14 );
   udLine14.SetWantsMouseNotifications( true );
   udLine14.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine14.SetLineWidth( (float)5 );
   udLine14.SetStartPosition( 267, 69 );
   udLine14.SetEndPosition( 267, 89 );
   udLine14.SetHasArrow( true );
   udLine14.SetArrowWidth( (float)10 );
   udLine14.SetArrowLength( (float)12 );

   udLine13 = new VoltageLine( "udLine13", "udLine13", this );
   AddComponent( udLine13 );
   udLine13.SetWantsMouseNotifications( true );
   udLine13.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine13.SetLineWidth( (float)5 );
   udLine13.SetStartPosition( 227, 69 );
   udLine13.SetEndPosition( 227, 89 );
   udLine13.SetHasArrow( true );
   udLine13.SetArrowWidth( (float)10 );
   udLine13.SetArrowLength( (float)12 );

   midiLearnToggle = new VoltageToggle( "midiLearnToggle", "midiLearnToggle", this, false, 0 );
   AddComponent( midiLearnToggle );
   midiLearnToggle.SetWantsMouseNotifications( false );
   midiLearnToggle.SetPosition( 280, 216 );
   midiLearnToggle.SetSize( 31, 31 );
   midiLearnToggle.SetSkin( "Blue Square" );
   midiLearnToggle.ShowOverlay( true );
   midiLearnToggle.SetOverlayText( "Learn" );
   midiLearnToggle.SetOverlayTextFont( "<Sans-Serif>", 10, false, false );
   midiLearnToggle.SetOverlayTextColor( new Color( 0, 0, 0 ) );
   midiLearnToggle.SetOverlayArea( 0, 0, 0, 0 );
   midiLearnToggle.SetOverlayTextJustification( VoltageButton.Justification.Centered );

   udLine12 = new VoltageLine( "udLine12", "udLine12", this );
   AddComponent( udLine12 );
   udLine12.SetWantsMouseNotifications( true );
   udLine12.SetLineColor( new Color( 176, 175, 205, 255 ) );
   udLine12.SetLineWidth( (float)5 );
   udLine12.SetStartPosition( 187, 69 );
   udLine12.SetEndPosition( 187, 89 );
   udLine12.SetHasArrow( true );
   udLine12.SetArrowWidth( (float)10 );
   udLine12.SetArrowLength( (float)12 );

   duLine12 = new VoltageLine( "duLine12", "duLine12", this );
   AddComponent( duLine12 );
   duLine12.SetWantsMouseNotifications( true );
   duLine12.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine12.SetLineWidth( (float)5 );
   duLine12.SetStartPosition( 177, 89 );
   duLine12.SetEndPosition( 177, 69 );
   duLine12.SetHasArrow( true );
   duLine12.SetArrowWidth( (float)10 );
   duLine12.SetArrowLength( (float)12 );

   duLine11 = new VoltageLine( "duLine11", "duLine11", this );
   AddComponent( duLine11 );
   duLine11.SetWantsMouseNotifications( true );
   duLine11.SetLineColor( new Color( 176, 175, 205, 255 ) );
   duLine11.SetLineWidth( (float)5 );
   duLine11.SetStartPosition( 137, 89 );
   duLine11.SetEndPosition( 137, 69 );
   duLine11.SetHasArrow( true );
   duLine11.SetArrowWidth( (float)10 );
   duLine11.SetArrowLength( (float)12 );
}



//-------------------------------------------------------------------------------
//  public void Initialize()

//  Initialize will get called shortly after your module's constructor runs. You can use it to
//  do any initialization that the auto-generated code doesn't handle.
//-------------------------------------------------------------------------------
@Override
public void Initialize()
{
   //[user-Initialize]   Add your own initialization code here

   int o = -3;
   
   ellipses[0]  = newEllipse(0,  13,  10 + o,  "ellipse0");
   ellipses[1]  = newEllipse(1,  53,  10 + o,  "ellipse1");
   ellipses[2]  = newEllipse(2,  93,  10 + o,  "ellipse2");
   ellipses[3]  = newEllipse(3,  133, 10 + o,  "ellipse3");
   ellipses[4]  = newEllipse(4,  173, 10 + o,  "ellipse4");
   ellipses[5]  = newEllipse(5,  213, 10 + o,  "ellipse5");
   ellipses[6]  = newEllipse(6,  253, 10 + o,  "ellipse6");
   ellipses[7]  = newEllipse(7,  293, 10 + o,  "ellipse7");

   ellipses[8]  = newEllipse(8,  13,  50 + o,  "ellipse8");
   ellipses[9]  = newEllipse(9,  53,  50 + o,  "ellipse9");
   ellipses[10] = newEllipse(10, 93,  50 + o,  "ellipse10");
   ellipses[11] = newEllipse(11, 133, 50 + o,  "ellipse11");
   ellipses[12] = newEllipse(12, 173, 50 + o,  "ellipse12");
   ellipses[13] = newEllipse(13, 213, 50 + o,  "ellipse13");
   ellipses[14] = newEllipse(14, 253, 50 + o,  "ellipse14");
   ellipses[15] = newEllipse(15, 293, 50 + o,  "ellipse15");

   ellipses[16] = newEllipse(16, 13,  90 + o,  "ellipse16");
   ellipses[17] = newEllipse(17, 53,  90 + o,  "ellipse17");
   ellipses[18] = newEllipse(18, 93,  90 + o,  "ellipse18");
   ellipses[19] = newEllipse(19, 133, 90 + o,  "ellipse19");
   ellipses[20] = newEllipse(20, 173, 90 + o,  "ellipse20");
   ellipses[21] = newEllipse(21, 213, 90 + o,  "ellipse21");
   ellipses[22] = newEllipse(22, 253, 90 + o,  "ellipse22");
   ellipses[23] = newEllipse(23, 293, 90 + o,  "ellipse23");

   ellipses[24] = newEllipse(24, 13,  130 + o, "ellipse24");
   ellipses[25] = newEllipse(25, 53,  130 + o, "ellipse25");
   ellipses[26] = newEllipse(26, 93,  130 + o, "ellipse26");
   ellipses[27] = newEllipse(27, 133, 130 + o, "ellipse27");
   ellipses[28] = newEllipse(28, 173, 130 + o, "ellipse28");
   ellipses[29] = newEllipse(29, 213, 130 + o, "ellipse29");
   ellipses[30] = newEllipse(30, 253, 130 + o, "ellipse30");
   ellipses[31] = newEllipse(31, 293, 130 + o, "ellipse31");

   ellipses[32] = newEllipse(32, 13,  170 + o, "ellipse32");
   ellipses[33] = newEllipse(33, 53,  170 + o, "ellipse33");
   ellipses[34] = newEllipse(34, 93,  170 + o, "ellipse34");
   ellipses[35] = newEllipse(35, 133, 170 + o, "ellipse35");
   ellipses[36] = newEllipse(36, 173, 170 + o, "ellipse36");
   ellipses[37] = newEllipse(37, 213, 170 + o, "ellipse37");
   ellipses[38] = newEllipse(38, 253, 170 + o, "ellipse38");
   ellipses[39] = newEllipse(39, 293, 170 + o, "ellipse39");

   inner_ellipses[0]  = newInnerEllipse(13,  10 + o,  "inner_ellipse0");
   inner_ellipses[1]  = newInnerEllipse(53,  10 + o,  "inner_ellipse1");
   inner_ellipses[2]  = newInnerEllipse(93,  10 + o,  "inner_ellipse2");
   inner_ellipses[3]  = newInnerEllipse(133, 10 + o,  "inner_ellipse3");
   inner_ellipses[4]  = newInnerEllipse(173, 10 + o,  "inner_ellipse4");
   inner_ellipses[5]  = newInnerEllipse(213, 10 + o,  "inner_ellipse5");
   inner_ellipses[6]  = newInnerEllipse(253, 10 + o,  "inner_ellipse6");
   inner_ellipses[7]  = newInnerEllipse(293, 10 + o,  "inner_ellipse7");

   inner_ellipses[8]  = newInnerEllipse(13,  50 + o,  "inner_ellipse8");
   inner_ellipses[9]  = newInnerEllipse(53,  50 + o,  "inner_ellipse9");
   inner_ellipses[10] = newInnerEllipse(93,  50 + o,  "inner_ellipse10");
   inner_ellipses[11] = newInnerEllipse(133, 50 + o,  "inner_ellipse11");
   inner_ellipses[12] = newInnerEllipse(173, 50 + o,  "inner_ellipse12");
   inner_ellipses[13] = newInnerEllipse(213, 50 + o,  "inner_ellipse13");
   inner_ellipses[14] = newInnerEllipse(253, 50 + o,  "inner_ellipse14");
   inner_ellipses[15] = newInnerEllipse(293, 50 + o,  "inner_ellipse15");

   inner_ellipses[16] = newInnerEllipse(13,  90 + o,  "inner_ellipse16");
   inner_ellipses[17] = newInnerEllipse(53,  90 + o,  "inner_ellipse17");
   inner_ellipses[18] = newInnerEllipse(93,  90 + o,  "inner_ellipse18");
   inner_ellipses[19] = newInnerEllipse(133, 90 + o,  "inner_ellipse19");
   inner_ellipses[20] = newInnerEllipse(173, 90 + o,  "inner_ellipse20");
   inner_ellipses[21] = newInnerEllipse(213, 90 + o,  "inner_ellipse21");
   inner_ellipses[22] = newInnerEllipse(253, 90 + o,  "inner_ellipse22");
   inner_ellipses[23] = newInnerEllipse(293, 90 + o,  "inner_ellipse23");

   inner_ellipses[24] = newInnerEllipse(13,  130 + o, "inner_ellipse24");
   inner_ellipses[25] = newInnerEllipse(53,  130 + o, "inner_ellipse25");
   inner_ellipses[26] = newInnerEllipse(93,  130 + o, "inner_ellipse26");
   inner_ellipses[27] = newInnerEllipse(133, 130 + o, "inner_ellipse27");
   inner_ellipses[28] = newInnerEllipse(173, 130 + o, "inner_ellipse28");
   inner_ellipses[29] = newInnerEllipse(213, 130 + o, "inner_ellipse29");
   inner_ellipses[30] = newInnerEllipse(253, 130 + o, "inner_ellipse30");
   inner_ellipses[31] = newInnerEllipse(293, 130 + o, "inner_ellipse31");

   inner_ellipses[32] = newInnerEllipse(13,  170 + o, "inner_ellipse32");
   inner_ellipses[33] = newInnerEllipse(53,  170 + o, "inner_ellipse33");
   inner_ellipses[34] = newInnerEllipse(93,  170 + o, "inner_ellipse34");
   inner_ellipses[35] = newInnerEllipse(133, 170 + o, "inner_ellipse35");
   inner_ellipses[36] = newInnerEllipse(173, 170 + o, "inner_ellipse36");
   inner_ellipses[37] = newInnerEllipse(213, 170 + o, "inner_ellipse37");
   inner_ellipses[38] = newInnerEllipse(253, 170 + o, "inner_ellipse38");
   inner_ellipses[39] = newInnerEllipse(293, 170 + o, "inner_ellipse39");

   lrLines[0]  = newLRLine(32,  17 + o, "lrline0");
   lrLines[1]  = newLRLine(72,  17 + o, "lrline1");
   lrLines[2]  = newLRLine(112, 17 + o, "lrline2");
   lrLines[3]  = newLRLine(152, 17 + o, "lrline3");
   lrLines[4]  = newLRLine(192, 17 + o, "lrline4");
   lrLines[5]  = newLRLine(232, 17 + o, "lrline5");
   lrLines[6]  = newLRLine(272, 17 + o, "lrline6");

   lrLines[7]  = newLRLine(32,  57 + o, "lrline7");
   lrLines[8]  = newLRLine(72,  57 + o, "lrline8");
   lrLines[9]  = newLRLine(112, 57 + o, "lrline9");
   lrLines[10] = newLRLine(152, 57 + o, "lrline10");
   lrLines[11] = newLRLine(192, 57 + o, "lrline11");
   lrLines[12] = newLRLine(232, 57 + o, "lrline12");
   lrLines[13] = newLRLine(272, 57 + o, "lrline13");

   lrLines[14] = newLRLine(32,  97 + o, "lrline14");
   lrLines[15] = newLRLine(72,  97 + o, "lrline15");
   lrLines[16] = newLRLine(112, 97 + o, "lrline16");
   lrLines[17] = newLRLine(152, 97 + o, "lrline17");
   lrLines[18] = newLRLine(192, 97 + o, "lrline18");
   lrLines[19] = newLRLine(232, 97 + o, "lrline19");
   lrLines[20] = newLRLine(272, 97 + o, "lrline20");

   lrLines[21] = newLRLine(32,  137 + o, "lrline21");
   lrLines[22] = newLRLine(72,  137 + o, "lrline22");
   lrLines[23] = newLRLine(112, 137 + o, "lrline23");
   lrLines[24] = newLRLine(152, 137 + o, "lrline24");
   lrLines[25] = newLRLine(192, 137 + o, "lrline25");
   lrLines[26] = newLRLine(232, 137 + o, "lrline26");
   lrLines[27] = newLRLine(272, 137 + o, "lrline27");

   lrLines[28] = newLRLine(32,  177 + o, "lrline28");
   lrLines[29] = newLRLine(72,  177 + o, "lrline29");
   lrLines[30] = newLRLine(112, 177 + o, "lrline30");
   lrLines[31] = newLRLine(152, 177 + o, "lrline31");
   lrLines[32] = newLRLine(192, 177 + o, "lrline32");
   lrLines[33] = newLRLine(232, 177 + o, "lrline33");
   lrLines[34] = newLRLine(272, 177 + o, "lrline34");

   rlLines[0] = newRLLine(32,  27 + o, "rlline0");
   rlLines[1] = newRLLine(72,  27 + o, "rlline1");
   rlLines[2] = newRLLine(112, 27 + o, "rlline2");
   rlLines[3] = newRLLine(152, 27 + o, "rlline3");
   rlLines[4] = newRLLine(192, 27 + o, "rlline4");
   rlLines[5] = newRLLine(232, 27 + o, "rlline5");
   rlLines[6] = newRLLine(272, 27 + o, "rlline6");

   rlLines[7]  = newRLLine(32,  67 + o, "rlline7");
   rlLines[8]  = newRLLine(72,  67 + o, "rlline8");
   rlLines[9]  = newRLLine(112, 67 + o, "rlline9");
   rlLines[10] = newRLLine(152, 67 + o, "rlline10");
   rlLines[11] = newRLLine(192, 67 + o, "rlline11");
   rlLines[12] = newRLLine(232, 67 + o, "rlline12");
   rlLines[13] = newRLLine(272, 67 + o, "rlline13");

   rlLines[14] = newRLLine(32,  107 + o, "rlline14");
   rlLines[15] = newRLLine(72,  107 + o, "rlline15");
   rlLines[16] = newRLLine(112, 107 + o, "rlline16");
   rlLines[17] = newRLLine(152,  107 + o, "rlline17");
   rlLines[18] = newRLLine(192,  107 + o, "rlline18");
   rlLines[19] = newRLLine(232,  107 + o, "rlline19");
   rlLines[20] = newRLLine(272,  107 + o, "rlline20");

   rlLines[21] = newRLLine(32,  147 + o, "rlline21");
   rlLines[22] = newRLLine(72,  147 + o, "rlline22");
   rlLines[23] = newRLLine(112, 147 + o, "rlline23");
   rlLines[24] = newRLLine(152,  147 + o, "rlline24");
   rlLines[25] = newRLLine(192,  147 + o, "rlline25");
   rlLines[26] = newRLLine(232,  147 + o, "rlline26");
   rlLines[27] = newRLLine(272,  147 + o, "rlline27");

   rlLines[28] = newRLLine(32,  187 + o, "rlline28");
   rlLines[29] = newRLLine(72,  187 + o, "rlline29");
   rlLines[30] = newRLLine(112, 187 + o, "rlline30");
   rlLines[31] = newRLLine(152,  187 + o, "rlline31");
   rlLines[32] = newRLLine(192,  187 + o, "rlline32");
   rlLines[33] = newRLLine(232,  187 + o, "rlline33");
   rlLines[34] = newRLLine(272,  187 + o, "rlline34");

   final int xoffset = 3;   
   
   for (int i = 0; i < NUM_BRIDGES; i++)
   {      
      int xStart = lrLines[i].GetStartX();
      int yStart = lrLines[i].GetStartY();      
      int xEnd   = lrLines[i].GetEndX();
      int yEnd   = lrLines[i].GetEndY();      
      lrLines[i].SetPosition(xStart + xoffset, yStart, xEnd + xoffset, yEnd);

      xStart = rlLines[i].GetStartX();
      yStart = rlLines[i].GetStartY();      
      xEnd   = rlLines[i].GetEndX();
      yEnd   = rlLines[i].GetEndY();      
      rlLines[i].SetPosition(xStart + xoffset, yStart, xEnd + xoffset, yEnd);
   }


   duLines[0] = newDULine(17,  32 + o, "duline0");
   duLines[1] = newDULine(57,  32 + o, "duline1");
   duLines[2] = newDULine(97,  32 + o, "duline2");
   duLines[3] = newDULine(137, 32 + o, "duline3");
   duLines[4] = newDULine(177, 32 + o, "duline4");
   duLines[5] = newDULine(217, 32 + o, "duline5");
   duLines[6] = newDULine(257, 32 + o, "duline6");
   duLines[7] = newDULine(297, 32 + o, "duline7");

   duLines[8]  = newDULine(17,  72 + o, "duline8");
   duLines[9]  = newDULine(57,  72 + o, "duline9");
   duLines[10] = newDULine(97,  72 + o, "duline10");
   duLines[11] = duLine11;
   duLines[12] = duLine12; 
   duLines[13] = duLine13; 
   duLines[14] = duLine14; 
   duLines[15] = duLine15; 

   duLines[16] = duLine16; 
   duLines[17] = duLine17; 
   duLines[18] = duLine18; 
   duLines[19] = duLine19; 
   duLines[20] = duLine20; 
   duLines[21] = duLine21; 
   duLines[22] = duLine22; 
   duLines[23] = duLine23; 
   
   duLines[24] = duLine24;
   duLines[25] = duLine25; 
   duLines[26] = duLine26; 
   duLines[27] = duLine27;
   duLines[28] = duLine28; 
   duLines[29] = duLine29; 
   duLines[30] = duLine30; 
   duLines[31] = duLine31; 

   udLines[0]  = udLine0; 
   udLines[1]  = udLine1; 
   udLines[2]  = udLine2; 
   udLines[3]  = udLine3; 
   udLines[4]  = udLine4; 
   udLines[5]  = udLine5; 
   udLines[6]  = udLine6; 
   udLines[7]  = udLine7;
   udLines[8]  = udLine8; ;
   udLines[9]  = udLine9; 
   udLines[10] = udLine10; 
   udLines[11] = udLine11; 
   udLines[12] = udLine12; 
   udLines[13] = udLine13; 
   udLines[14] = udLine14; 
   udLines[15] = udLine15;
   udLines[16] = udLine16; 
   udLines[17] = udLine17; 
   udLines[18] = udLine18; 
   udLines[19] = udLine19; 
   udLines[20] = udLine20;
   udLines[21] = udLine21; 
   udLines[22] = udLine22; 
   udLines[23] = udLine23; 
   udLines[24] = udLine24; 
   udLines[25] = udLine25; 
   udLines[26] = udLine26; 
   udLines[27] = udLine27; 
   udLines[28] = udLine28; 
   udLines[29] = udLine29; 
   udLines[30] = udLine30; 
   udLines[31] = udLine31; 
   
   for (int i = 0; i < NUM_LADDERS; i++)
   {      
      int xStart = duLines[i].GetStartX();
      int yStart = duLines[i].GetStartY();      
      int xEnd   = duLines[i].GetEndX();
      int yEnd   = duLines[i].GetEndY();      
      duLines[i].SetPosition(xStart + xoffset, yStart, xEnd + xoffset, yEnd);

      xStart = udLines[i].GetStartX();
      yStart = udLines[i].GetStartY();      
      xEnd   = udLines[i].GetEndX();
      yEnd   = udLines[i].GetEndY();      
      udLines[i].SetPosition(xStart + xoffset, yStart, xEnd + xoffset, yEnd);
   }
   
   MySelector.setSceneButton(0, sceneButton1);
   MySelector.setSceneButton(1, sceneButton2);
   MySelector.setSceneButton(2, sceneButton3);
   MySelector.setSceneButton(3, sceneButton4);
   MySelector.setSceneButton(4, sceneButton5);
   MySelector.setSceneButton(5, sceneButton6);
   MySelector.setSceneButton(6, sceneButton7);
   MySelector.setSceneButton(7, sceneButton8);
   
   MySelector.setSceneValue(0, (byte) 0);
   MySelector.setSceneValue(1, (byte) 0);
   MySelector.setSceneValue(2, (byte) 0);
   MySelector.setSceneValue(3, (byte) 0);
   MySelector.setSceneValue(4, (byte) 0);
   MySelector.setSceneValue(5, (byte) 0);
   MySelector.setSceneValue(6, (byte) 0);
   MySelector.setSceneValue(7, (byte) 0);
   
   MySelector.setTemporarySceneMarker(0, sceneMarker1);
   MySelector.setTemporarySceneMarker(1, sceneMarker2);
   MySelector.setTemporarySceneMarker(2, sceneMarker3);
   MySelector.setTemporarySceneMarker(3, sceneMarker4);
   MySelector.setTemporarySceneMarker(4, sceneMarker5);
   MySelector.setTemporarySceneMarker(5, sceneMarker6);
   MySelector.setTemporarySceneMarker(6, sceneMarker7);
   MySelector.setTemporarySceneMarker(7, sceneMarker8);
   
   calculatePossiblePaths();
   
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      stepVal1[i] = 0;
      stepVal2[i] = 0;
      triggers[i] = 1;
      outVal1[i] = 0.0f;
      outVal2[i] = 0.0f;
   }
   
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      duProbs[i] = MAX_PROB;
      udProbs[i] = MAX_PROB;
   }

   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      lrProbs[i] = MAX_PROB;
      rlProbs[i] = MAX_PROB;
   }

   startEllipse = 0;
   nextStartEllipse = -1;
   oldStartEllipse = -1;
   selectedEllipse = 0;
   entryMode = 0;
   
   lastCV2 = 0.0f;

   StartGuiUpdateTimer();
   
   waitForReset = false;
   reset_block = RESET_SAMPLE_DISTANCE;
   lastResetState = 0.0f;
   lastPitch = 0.0f;
   
   triggerIn = false;
   timerNumber = 0;
   
   stepIndex = 0;
   lastStepIndex = 0;
   
   lastDirection = directions.EAST; 
   
   MySelector.deactivateScreenMarkers();
   MySelector.showScreenMarkers();
   
   amtRandomness = 0.0f;



   //[/user-Initialize]
}


//-------------------------------------------------------------------------------
//  public void Destroy()

//  Destroy will get called just before your module gets deleted. You can use it to perform any
//  cleanup that's not handled automatically by Java.
//-------------------------------------------------------------------------------
@Override
public void Destroy()
{
   super.Destroy();
   //[user-Destroy]   Add your own module-getting-deleted code here



   //[/user-Destroy]
}


//-------------------------------------------------------------------------------
//  public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )

//  Notify will get called when various events occur - control values changing, timers firing, etc.
//-------------------------------------------------------------------------------
@Override
public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )
{
   //[user-Notify]   Add your own notification handling code between this line and the notify-close comment
   switch( notification )
   {
      case Knob_Changed:   // doubleValue is the new VoltageKnob value
      {            
         if (component == dataKnob)
         {
            if (selectedEllipse >= 0)
            {
               if (entryMode == 0) // Pitch
               {
                  double dVal = Math.max(0, Math.min(NUM_PITCHES, Math.floor((NUM_PITCHES + 1) * doubleValue)));
                  int newVal = (int) dVal;                  
                  stepVal1[selectedEllipse] = (byte) dVal;
                  outVal1[selectedEllipse] = dVal / 12.0f;
                  printPitchName(newVal);
                  drawEllipse(selectedEllipse);

               }
               else if (entryMode == 1) // CV 2
               {
                  double dVal = Math.max(0, Math.min(127, Math.floor(128 * doubleValue))); 
                  int newVal = (int) dVal;
                  stepVal2[selectedEllipse] = (byte) newVal;
                  outVal2[selectedEllipse] = dVal * (5.0f / 127.0f);
                  dataDisplay.SetText( " " + newVal + " ");
                  drawEllipse(selectedEllipse);
               }
               else if (entryMode == 2) // Trigger
               {
                  byte b; 
                  triggers[selectedEllipse] = b = (byte) ((doubleValue < 0.5f) ? 0 : 1);
                  if (b > 0)
                  {
                     dataDisplay.SetText(" on ");
                  }
                  else
                  {
                     dataDisplay.SetText(" off ");
                  }
                  drawEllipse(selectedEllipse);
               }
               else if (entryMode == 3) // Eastwards ....
               {
                  if (((selectedEllipse + 1) % 8) == 0)
                  {
                     dataDisplay.SetText( "---");
                  }
                  else
                  {
                     int newVal = Math.max(0, Math.min(MAX_PROB, (int) Math.round((MAX_PROB * doubleValue))));
                     printProbability(newVal);
                     int Row     = selectedEllipse / 8;                     
                     int Column  = selectedEllipse % 8;
                     int bridgeIndex = Row * 7 + Column;
                     lrProbs[bridgeIndex] = (byte) newVal;
                     setArrowColor(lrLines[bridgeIndex], newVal);
                  }
               }
               else if (entryMode == 4) // Southwards ...
               {
                  if (selectedEllipse >= 32)
                  {
                     dataDisplay.SetText( "---");
                  }
                  else
                  {
                     int newVal = Math.max(0, Math.min(MAX_PROB, (int) Math.round((MAX_PROB * doubleValue))));
                     printProbability(newVal);
                     int Row     = selectedEllipse / 8;                     
                     int Column  = selectedEllipse % 8;
                     int ladderIndex = Row * 8 + Column;
                     udProbs[ladderIndex] = (byte) newVal;
                     setArrowColor(udLines[ladderIndex], newVal);
                  }
               }
               else if (entryMode == 5) // Westwards 
               {                
                  if ((selectedEllipse % 8) == 0)
                  {
                     dataDisplay.SetText( "---");
                  }
                  else
                  {
                     int previousEllipse = selectedEllipse - 1;
                     int newVal = Math.max(0, Math.min(MAX_PROB, (int) Math.round((MAX_PROB * doubleValue))));
                     printProbability(newVal);
                     int Row     = previousEllipse / 8;                    
                     int Column  = previousEllipse % 8;                  
                     int bridgeIndex = Row * 7 + Column;
                     rlProbs[bridgeIndex] = (byte) newVal;
                     setArrowColor(rlLines[bridgeIndex], newVal);
                  }
               }
               else if (entryMode == 6) // Northwards
               {
                  if (selectedEllipse < 8)
                  {
                     dataDisplay.SetText( "---");
                  }
                  else
                  {
                     int newVal = Math.max(0, Math.min(MAX_PROB, (int) Math.round((MAX_PROB * doubleValue))));
                     printProbability(newVal);
                     int lowerEllipse = selectedEllipse - 8;
                     int Row     = lowerEllipse / 8;                    
                     int Column  = lowerEllipse % 8;
                     int ladderIndex = Row * 8 + Column;       
                     duProbs[ladderIndex] = (byte) newVal;
                     setArrowColor(duLines[ladderIndex], newVal);
                  }
               }
            }
         }
      }
      break;
   
      case Slider_Changed:   // doubleValue is the new slider value
      {
      }
      break;
   
      case Button_Changed:   // doubleValue is the new button/toggle button value
      {
         adjustSceneSelection();
      }
      break;
   
      case Switch_Changed:   // doubleValue is the new switch value
      {
      }
      break;
   
      case Jack_Connected:   // longValue is the new cable ID
      {
         if (component == sceneSelectJack)
         {
            MySelector.activateScreenMarkers();
            adjustSceneSelection();
            oldStartEllipse = -1;
            redrawAllBorders();
         }
      }
      break;
   
      case Jack_Disconnected:   // All cables have been disconnected from this jack
      {
         if (component == sceneSelectJack)
         {
            MySelector.deactivateScreenMarkers();
            adjustSceneSelection();
            oldStartEllipse = -1;
            redrawAllBorders();
         }
      }
      break;

      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {         
         if (midiLearnToggle.GetValue() > 0 && lastMIDIPitch >= 0)
         {
            doLearning();
            lastMIDIPitch = -1;
         }
                
         if (!MySelector.areMarkersActive() && MySelector.areMarkersVisible())
         {    
            MySelector.turnAllSceneMarkersOff();
         }
         else if (MySelector.areMarkersActive())
         {
            MySelector.lightSceneMarkers();
         }
       
         adjustSceneSelection();
         
         if (oldStartEllipse >= 0 && oldStartEllipse != startEllipse)
         {
            drawEllipseBorder(startEllipse);
            drawEllipseBorder(oldStartEllipse);
            oldStartEllipse = -1;
         }

         timerNumber++;
         
         if (timerNumber % 2 == 0)
         {
            if (triggerIn == true)
            {
               inClockLED.SetValue(1.0);
               triggerIn = false;
               
               if (stepIndex >= 0 && stepIndex < NUM_ELLIPSES)
               {
                  if (lastStepIndex != stepIndex)
                  {
                     drawEllipseBorder(lastStepIndex);
                     lastStepIndex = stepIndex;
                  }
                  
                  int size =  stepIndex == startEllipse ? START_ELLIPSE_SIZE : 1;
                  
                  if (stepIndex == selectedEllipse)
                  {
                     ellipses[stepIndex].SetBorderSize( size ); 
                     ellipses[stepIndex].SetBorderColor( GREEN );
                  }
                  else
                  {
                     ellipses[stepIndex].SetBorderSize( size ); 
                     ellipses[stepIndex].SetBorderColor( RED );
                  }
               }
            }
            else
            {
               inClockLED.SetValue(0.0);
            }
         }
         else
         {
            inClockLED.SetValue(0.0);	
         }
      }
      break;
   
      case Object_MouseMove:   // called when mouse is over an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_MouseLeave:  // called when mouse leaves an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_LeftButtonDown:   // called when user left-clicks on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
               
         for (int i = 0; i < NUM_ELLIPSES; i++)
         {
            if (component == ellipses[i])
            {
               changeEllipse(i);
            }
         }
         
         if (component == modeButtonPlus)
         {
            entryMode++;
            if (entryMode >= NUM_ENTRY_MODES)   
            {
               entryMode = 0;
            }
            printEntryMode(entryMode);
            printEllipseData(selectedEllipse);
         }         
         else if (component == modeButtonMinus)
         {
            entryMode--;
            if (entryMode < 0)   
            {
               entryMode = NUM_ENTRY_MODES - 1;
            }
            printEntryMode(entryMode);
            printEllipseData(selectedEllipse);
         }             
         else if (component == setStartButton)
         {
            nextStartEllipse = selectedEllipse;           
            MySelector.setSelectedVal(selectedEllipse);
         }
         else if (component == resetButton)
         {
            waitForReset = true;
         }              
         else if (component == menuLabel)
         {
            String[] options = {
               
                  "{disabled}Macro Commands:", // {disabled} means your can't select this one

                  "{sep}", // this is a separator line. 
                  
                  "{{Open}}... all horizontal lanes", 
                  "{{Open}}... all vertical lanes",
                   
                  "{{Close}}... all horizontal lanes",
                  "{{Close}}... all vertical lanes",

                  "{sep}", // this is a separator line. 
                  
                  "{{Raise all pitches}}... one octave", 
                  "{{Raise all pitches}}... one semitone",
                  "{{Lower all pitches}}... one octave", 
                  "{{Lower all pitches}}... one semitone",  

                  "{sep}", // this is a separator line. 
                  "{disabled}Connection Presets:", // {disabled} means your can't select this one
                  "{sep}", // this is a separator line. 
                  
                  "Necklace", // 0
                  "Snail shell", // 1 
                  "Dwarven march", // 4
                  "Kindergarten", // 5
                  "Running bunny", // 3
                  "Lumberjack dance", // 6
                  "Sailor's walk", // 7
                  "Riverbanks", // 2
                  "Twin Tree", // 8
                  "Islands" // 9
               };
               
            int result = ShowDropDownMenu(options, -1, component);
               
            final int LEN_INTRO = 2; 
            final int LEN_BRIDGE_MACROS = 4; 
            final int START_PITCH_MACROS = LEN_INTRO + LEN_BRIDGE_MACROS + 1;
            final int NUM_TRANSPOSITIONS = 4;
            final int START_TEMPLATES = START_PITCH_MACROS + NUM_TRANSPOSITIONS + 3;
               
            if ((result >= LEN_INTRO) && (result < START_PITCH_MACROS))
            {
               int iresult = result - LEN_INTRO;
               switch (iresult)
               {
                  case 0:
                  enableAllBridges();
                  break;
                  
                  case 1:
                  enableAllLadders();
                  break;
                  
                  case 2:
                  disableAllBridges();
                  break;
                  
                  case 3:
                  disableAllLadders();
                  break;
               }
            }
            else if ((result >= START_PITCH_MACROS) && (result < START_PITCH_MACROS + 4))
            {
               int iresult = result - START_PITCH_MACROS;
               switch (iresult)
               {
                  case 0:
                  transposeEverything(12);
                  break;
                  
                  case 1:
                  transposeEverything(1);
                  break;

                  case 2:
                  transposeEverything(-12);
                  break;
                  
                  case 3:
                  transposeEverything(-1);
                  break;
               }
               
            }
            else if (result >= START_TEMPLATES)
            {
               int iresult = result - START_TEMPLATES;
               switch (iresult)
               {
                  case 0: fillConnectionTemplate(connectionTemplate_00); break;
                  case 1: fillConnectionTemplate(connectionTemplate_01); break;                  
                  case 2: fillConnectionTemplate(connectionTemplate_04); break;
                  case 3: fillConnectionTemplate(connectionTemplate_05); break;
                  case 4: fillConnectionTemplate(connectionTemplate_03); break;
                  case 5: fillConnectionTemplate(connectionTemplate_06); break;
                  case 6: fillConnectionTemplate(connectionTemplate_07); break;                  
                  case 7: fillConnectionTemplate(connectionTemplate_02); break;
                  case 8: fillConnectionTemplate(connectionTemplate_08); break;
                  case 9: fillConnectionTemplate(connectionTemplate_09); break;
               }
               redrawAllConnections();
            }
            
            printEllipseData(selectedEllipse);
         }
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_RightButtonDown:   // called when user releases right mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {                     
         for (int i = 0; i < NUM_ELLIPSES; i++)
         {
            if (component == ellipses[i])
            {
               changeEllipse(i);
            
               String tieEastString;
               String tieSouthString;
               String tieWestString;
               String tieNorthString;

               if (isPossiblePath(i, 0))
               {
                  tieEastString = "Tie to the east";
               }
               else
               {
                  tieEastString = "{disabled}Tie to the east";
               }

               if (isPossiblePath(i, 1))
               {
                  tieSouthString = "Tie to the south";
               }
               else
               {
                  tieSouthString = "{disabled}Tie to the south";
               }

               if (isPossiblePath(i, 2))
               {
                  tieWestString = "Tie to the west";
               }
               else
               {
                  tieWestString = "{disabled}Tie to the west";
               }

               if (isPossiblePath(i, 3))
               {
                  tieNorthString = "Tie to the north";
               }
               else
               {
                  tieNorthString = "{disabled}Tie to the north";
               }
            
               String[] options = 
                  {     
                     "Close all exiting lanes", 
                      "{sep}", // this is a separator line.
                      
                     tieEastString,
                     tieSouthString,
                     tieWestString,
                     tieNorthString,

                     "{sep}", 

                     "{{Raise pitch}}... one octave", 
                     "{{Raise pitch}}... one semitone",
                     "{{Lower pitch}}... one octave", 
                     "{{Lower pitch}}... one semitone"
                  };
               
               int result = ShowDropDownMenu(options, -1, component);
           
               if (result >= 0)
               {
                  switch (result)
                  {
                     case 0:
                     if (((selectedEllipse + 1) % 8) != 0) // East ...
                     {
                        int newVal = 0;
                        int Row     = selectedEllipse / 8;                     
                        int Column  = selectedEllipse % 8;
                        int bridgeIndex = Row * 7 + Column;
                        lrProbs[bridgeIndex] = (byte) newVal;
                        setArrowColor(lrLines[bridgeIndex], newVal);
                     } 
                     
                     if (selectedEllipse < 32) // South ...
                     {
                        int newVal = 0;
                        int Row     = selectedEllipse / 8;                     
                        int Column  = selectedEllipse % 8;
                        int ladderIndex = Row * 8 + Column;
                        udProbs[ladderIndex] = (byte) newVal;
                        setArrowColor(udLines[ladderIndex], newVal);
                     }
                     
                     if ((selectedEllipse % 8) != 0) // West ...
                     {                     
                        int newVal = 0;
                        int previousEllipse = selectedEllipse - 1;
                        int Row     = previousEllipse / 8;                    
                        int Column  = previousEllipse % 8;                  
                        int bridgeIndex = Row * 7 + Column;
                        rlProbs[bridgeIndex] = (byte) newVal;
                        setArrowColor(rlLines[bridgeIndex], newVal);
                     }
                  
                     if (selectedEllipse >= 8) // North ...
                     {
                        int newVal = 0;
                        int lowerEllipse = selectedEllipse - 8;
                        int Row     = lowerEllipse / 8;                    
                        int Column  = lowerEllipse % 8;
                        int ladderIndex = Row * 8 + Column;       
                        duProbs[ladderIndex] = (byte) newVal;
                        setArrowColor(duLines[ladderIndex], newVal);
                     }
                     printEllipseData(selectedEllipse);
                     break;

                     case 2:
                     if (isPossiblePath(selectedEllipse, 0)) prolongSelectedNote(selectedEllipse, 0);
                     break;

                     case 3:
                     if (isPossiblePath(selectedEllipse, 1)) prolongSelectedNote(selectedEllipse, 1);
                     break;

                     case 4:
                     if (isPossiblePath(selectedEllipse, 2)) prolongSelectedNote(selectedEllipse, 2);
                     break;

                     case 5:
                     if (isPossiblePath(selectedEllipse, 3)) prolongSelectedNote(selectedEllipse, 3);
                     break;

                     case 7:
                     transposeSelected(12);
                     break;
                  
                     case 8:
                     transposeSelected(1);
                     break;

                     case 9:
                     transposeSelected(-12);
                     break;
                  
                     case 10:
                     transposeSelected(-1);
                     break;
                  }
               }
            }
         }
  
      }
      break;
   
      case Object_RightButtonUp:   // called when user right-clicks on an object that receives mouse notifications
      {
      }
      break;
   
      case Object_LeftButtonDoubleClick: // called when user left-button double-clicks on an object that receives mouse notifications
      {
      }
      break;
   
      // Less common notifications:
   
      case Named_Timer:   // object contains a String with the name of the timer that has fired
      {
      }
      break;
   
      case Canvas_Painting:   // About to paint canvas.  object is a java.awt.Rectangle with painting boundaries
      {
      }
      break;
   
      case Canvas_Painted:   // Canvas painting is complete
      {
      }
      break;
   
      case Control_DragStart:    // A user has started dragging on a control that has been marked as draggable
      {
      }
      break;
   
      case Control_DragOn:       // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragOff:      // This control has been dragged over during a drag operation. object contains the dragged object
      {
      }
      break;
   
      case Control_DragEnd:      // A user has ended their drag on a control that has been marked as draggable
      {
      }
      break;
   
      case Label_Changed:        // The text of an editable text control has changed
      {
      }
      break;
   
      case SoundPlayback_Start:   // A sound has begun playback
      {
      }
      break;
   
      case SoundPlayback_End:     // A sound has ended playback
      {
      }
      break;
   
      case Scrollbar_Position:    // longValue is the new scrollbar position
      {
      }
      break;
   
      case PolyVoices_Changed:    // longValue is the new number of poly voices
      {
      }
      break;
   
      case File_Dropped:     // 'object' is a String containing the file path
      {
      }
      break;
   
      case Preset_Loading_Start:   // called when preset loading begins
      {
      }
      break;
   
      case Preset_Loading_Finish:  // called when preset loading finishes
      {
      }
      break;
   
      case Variation_Loading_Start:    // sent when a variation is about to load
      {
      }
      break;
   
      case Variation_Loading_Finish:   // sent when a variation has just finished loading
      {
      }
      break;
   
      case Tempo_Changed:     // doubleValue is the new tempo
      {
      }
      break;
   
      case Randomized:     // called when the module's controls get randomized
      {
         initRandomized();
      }
      break;
   
      case VariationListChanged:   // sent when a variation gets added, deleted, or renamed, or the variations list gets reordered
      {
      }
      break;
   
      case Key_Press:     // sent when module has keyboard focus and a key is pressed; object is a VoltageKeyPressInfo object
      {         
         VoltageKeyPressInfo info = (VoltageKeyPressInfo) object;
         if (info.IsShiftKeyDown())
         {
            if (info.IsRightArrowKey())
            {
               if (isPossiblePath(selectedEllipse, 0))
               {
                  changeEllipse(selectedEllipse + 1);
               }
            }
            else if (info.IsDownArrowKey())
            {
               if (isPossiblePath(selectedEllipse, 1))
               {
                  changeEllipse(selectedEllipse + 8);
               }
            }
            else if (info.IsLeftArrowKey())
            {
               if (isPossiblePath(selectedEllipse, 2))
               {
                  changeEllipse(selectedEllipse - 1);
               }
            }
            else if (info.IsUpArrowKey())
            {
               if (isPossiblePath(selectedEllipse, 3))
               {
                  changeEllipse(selectedEllipse - 8);
               }
            }
         }
      }
      break;
   
      case Reset:    // sent when the module has been reset to default settings
      {
         init();
      }
      break;
   
      case Keyboard_NoteOn:   // sent when a note has been pressed on a VoltageKeyboard object. longValue is the note value ( 0-127 )
      {
      }
      break;
   
      case Keyboard_NoteOff:   // sent when a note has been released on a VoltageKeyboard object. longValue is the note value ( 0-127 )
      {
      }
      break;
   
      case Curve_Changed:   // sent when user has edited a curve's value. 'object' will be a VoltageCurve.CurveChangeNotification object.
      {
      }
      break;
   }



   return false;

   //[/user-Notify]
}


//-------------------------------------------------------------------------------
//  public void ProcessSample()

//  ProcessSample is called once per sample. Usually it's where you read
//  from input jacks, process audio, and write it to your output jacks.
//  Since ProcesssSample gets called 48,000 times per second, offload CPU-intensive operations
//  to other threads when possible and avoid calling native functions.
//-------------------------------------------------------------------------------
@Override
public void ProcessSample()
{
   //[user-ProcessSample]   Add your own process-sampling code here

   ArrayList<ShortMessage> events = midiInputJack.GetMessages();

   // events will be non-null if there are
   // MIDI events to process
   if (events != null)
   {
      int numEvents = events.size();   
      for (int ix = 0; ix < numEvents; ix++)
      {
         ShortMessage event = events.get(ix);
         
         // If a Note On message is received..
         if (event.getCommand() == ShortMessage.NOTE_ON)
         {
            int noteValue = event.getData1();
            if (lastMIDIPitch < 0) 
            {
               lastMIDIPitch = noteValue;
               lastMIDIVelo = event.getData2();
            }
            
         }
      }
   }   
   
   MySelector.processSample();
   
   if (sceneSelectJack.IsConnected())
   {
      double sceneSelectVal = Math.max(0.0f, sceneSelectJack.GetValue()) * 1.6f;
      
      byte newSceneSelectVal = MySelector.processSelectVal(sceneSelectVal);
      
      if (newSceneSelectVal >= 0)
      {    
         if (newSceneSelectVal != startEllipse)
         {
            oldStartEllipse = startEllipse; 
            startEllipse = newSceneSelectVal; 
         }
         nextStartEllipse = -1;
      }
   }
   else
   {   
      if (nextStartEllipse >= 0 && nextStartEllipse != startEllipse)
      {
         oldStartEllipse = startEllipse;
         startEllipse = nextStartEllipse;
         nextStartEllipse = -1;
      }
   }
   
   if (!clockJack.IsConnected())
   {
      clockTrigger.init();
   }

   if (reset_block > 0)
   {
      reset_block--;
   }
   
   double inSample = clockJack.GetValue();
   double resetVal = resetJack.GetValue();
   
   if (resetVal >= 4.0)
   {
      if (lastResetState < 4.0)
      {
         waitForReset = true;
      }
   }
   lastResetState = resetVal;
   
   // MyGateProcessor.Process();
   boolean triggering = false;
   
   if (clockTrigger.ProcessSample(inSample))
   {
         if ((waitForReset == true) && (reset_block <= 0))
         {
            stepIndex = startEllipse;
            reset_block = RESET_SAMPLE_DISTANCE;
            waitForReset = false;
            lastDirection = directions.EAST; 
            triggering = checkTrigger(stepIndex);
         }
         else
         {
            byte newStepIndex = stepIndex;

            int bridgeIndexEast  = possiblePaths[stepIndex][0];
            int bridgeIndexSouth = possiblePaths[stepIndex][1];
            int bridgeIndexWest  = possiblePaths[stepIndex][2];
            int bridgeIndexNorth = possiblePaths[stepIndex][3];

            double newRandom = Values.FastRandom();
            int intRandom = (int) (MAX_PROB * newRandom);
            
            boolean goEast  = (bridgeIndexEast  >= 0) ? (intRandom < lrProbs[bridgeIndexEast])  : false;
            boolean goSouth = (bridgeIndexSouth >= 0) ? (intRandom < udProbs[bridgeIndexSouth]) : false;
            boolean goWest  = (bridgeIndexWest  >= 0) ? (intRandom < rlProbs[bridgeIndexWest])  : false;
            boolean goNorth = (bridgeIndexNorth >= 0) ? (intRandom < duProbs[bridgeIndexNorth]) : false;
            
            if (lastDirection == directions.EAST)
            {
               if (goEast)
               {
                  newStepIndex = (byte) (stepIndex + 1);
                  lastDirection = directions.EAST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goSouth)
               {
                  newStepIndex = (byte) (stepIndex + 8);         
                  lastDirection = directions.SOUTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goNorth)
               {
                  newStepIndex = (byte) (stepIndex - 8);               
                  lastDirection = directions.NORTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goWest)
               {
                  newStepIndex = (byte) (stepIndex - 1);               
                  lastDirection = directions.WEST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else
               {
                  if (aporiaSwitch.GetValue() > 0.0f)
                  {
                     newStepIndex = startEllipse;
                     lastDirection = directions.EAST; 
                     triggering = checkTrigger(newStepIndex);
                  }
               }
            }
            else if (lastDirection == directions.SOUTH)
            {
               if (goSouth)
               {
                  newStepIndex = (byte) (stepIndex + 8);               
                  lastDirection = directions.SOUTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goWest)
               {
                  newStepIndex = (byte) (stepIndex - 1);               
                  lastDirection = directions.WEST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goEast)
               {
                  newStepIndex = (byte) (stepIndex + 1);
                  lastDirection = directions.EAST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goNorth)
               {
                  newStepIndex = (byte) (stepIndex - 8);               
                  lastDirection = directions.NORTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else
               {
                  if (aporiaSwitch.GetValue() > 0.0f)
                  {
                     newStepIndex = startEllipse;
                     lastDirection = directions.EAST; 
                     triggering = checkTrigger(newStepIndex);
                  }
               }
            }
            else if (lastDirection == directions.WEST)
            {
               if (goWest)
               {
                  newStepIndex = (byte) (stepIndex - 1);               
                  lastDirection = directions.WEST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goNorth)
               {
                  newStepIndex = (byte) (stepIndex - 8);               
                  lastDirection = directions.NORTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goSouth)
               {
                  newStepIndex = (byte) (stepIndex + 8);               
                  lastDirection = directions.SOUTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goEast)
               {
                  newStepIndex = (byte) (stepIndex + 1);
                  lastDirection = directions.EAST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else
               {
                  if (aporiaSwitch.GetValue() > 0.0f)
                  {
                     newStepIndex = startEllipse;
                     lastDirection = directions.EAST; 
                     triggering = checkTrigger(newStepIndex);
                  }
               }
            }
            else if (lastDirection == directions.NORTH)
            {
               if (goNorth)
               {
                  newStepIndex = (byte) (stepIndex - 8);               
                  lastDirection = directions.NORTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goEast)
               {
                  newStepIndex = (byte) (stepIndex + 1);
                  lastDirection = directions.EAST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goWest)
               {
                  newStepIndex = (byte) (stepIndex - 1);               
                  lastDirection = directions.WEST; 
                  triggering = checkTrigger(newStepIndex);
               }
               else if (goSouth)
               {
                  newStepIndex = (byte) (stepIndex + 8);               
                  lastDirection = directions.SOUTH; 
                  triggering = checkTrigger(newStepIndex);
               }
               else
               {
                  if (aporiaSwitch.GetValue() > 0.0f)
                  {
                     newStepIndex = startEllipse;
                     lastDirection = directions.EAST; 
                     triggering = checkTrigger(newStepIndex);
                  }
               }
            }

            stepIndex = newStepIndex;
         }

         triggerIn = true;
   }
   
   if (stepVal1[stepIndex] < NUM_PITCHES)
   {  
      lastPitch = outVal1[stepIndex];       
   }
   outputJack1.SetValue(lastPitch);

   double cv2Val = outVal2[stepIndex]; 
   lastCV2 = lastCV2 * 0.99f + cv2Val * 0.01f;;
   outputJack2.SetValue(lastCV2);
   
   outputJack3.SetValue(triggering ? 5.0f : 0.0f);


   //[/user-ProcessSample]
}


//-------------------------------------------------------------------------------
//  public String GetTooltipText( VoltageComponent component )

//  Gets called when a tooltip is about to display for a control. Override it if
//  you want to change what the tooltip displays - if you want a knob to work in logarithmic fashion,
//  for instance, you can translate the knob's current value to a log-based string and display it here.
//-------------------------------------------------------------------------------
@Override
public String GetTooltipText( VoltageComponent component )
{
   //[user-GetTooltipText]   Add your own code here



   return super.GetTooltipText( component );
   //[/user-GetTooltipText]
}


//-------------------------------------------------------------------------------
//  public void EditComponentValue( VoltageComponent component, double newValue, String newText )

//  Gets called after a user clicks on a tooltip and types in a new value for a control. Override this if
//  you've changed the default tooltip display (translating a linear value to logarithmic, for instance)
//  in GetTooltipText().
//-------------------------------------------------------------------------------
@Override
public void EditComponentValue( VoltageComponent component, double newValue, String newText )
{
   //[user-EditComponentValue]   Add your own code here



   //[/user-EditComponentValue]
   super.EditComponentValue( component, newValue, newText );
}


//-------------------------------------------------------------------------------
//  public void OnUndoRedo( String undoType, double newValue, Object optionalObject )

//  If you've created custom undo events via calls to CreateUndoEvent, you'll need to
//  process them in this function when they get triggered by undo/redo actions.
//-------------------------------------------------------------------------------
@Override
public void OnUndoRedo( String undoType, double newValue, Object optionalObject )
{
   //[user-OnUndoRedo]   Add your own code here

   if (undoType == "changeTuning")
   {  
      // dataDisplay.SetText("refresh " + selectedScene + " ");
      int len = stepVal1.length;
      byte[] copiedArray_1 = new byte[len];
      System.arraycopy(stepVal1, 0, copiedArray_1, 0, len);
      byte[] copiedArray_2 = (byte[]) optionalObject;
      System.arraycopy(copiedArray_2, 0, stepVal1, 0, len);
      System.arraycopy(copiedArray_1, 0, copiedArray_2, 0, len);
      redrawAllEllipses();
      prepareOutvals();
   }
   else if (undoType == "changeCV2s")
   {  
      int len = stepVal2.length;
      byte[] copiedArray_1 = new byte[len];
      System.arraycopy(stepVal2, 0, copiedArray_1, 0, len);
      byte[] copiedArray_2 = (byte[]) optionalObject;
      System.arraycopy(copiedArray_2, 0, stepVal2, 0, len);
      System.arraycopy(copiedArray_1, 0, copiedArray_2, 0, len);
      redrawAllEllipses();
      prepareOutvals();
   }
   else if (undoType == "changeTriggers")
   {  
      int len = triggers.length;
      byte[] copiedArray_1 = new byte[len];
      System.arraycopy(triggers, 0, copiedArray_1, 0, len);
      byte[] copiedArray_2 = (byte[]) optionalObject;
      System.arraycopy(copiedArray_2, 0, triggers, 0, len);
      System.arraycopy(copiedArray_1, 0, copiedArray_2, 0, len);
      redrawAllEllipses();
      prepareOutvals();
   }
   else if (undoType == "changeProbabilities")
   {  
      int lenLR = lrProbs.length;
      int lenRL = rlProbs.length;
      int lenDU = duProbs.length;
      int lenUD = udProbs.length;
      
      byte[] copiedArray_1 = copyEverything();
      byte[] copiedArray_2 = (byte[]) optionalObject;
      
      System.arraycopy(copiedArray_2, 0, lrProbs, 0, lenLR);
      System.arraycopy(copiedArray_2, lenLR, rlProbs, 0, lenRL); 
      System.arraycopy(copiedArray_2, lenLR + lenRL, duProbs, 0, lenDU);
      System.arraycopy(copiedArray_2, lenLR + lenRL + lenDU, udProbs, 0, lenUD);

      System.arraycopy(copiedArray_1, 0, copiedArray_2, 0, lenLR);
      System.arraycopy(copiedArray_1, lenLR, copiedArray_2, lenLR, lenRL); 
      System.arraycopy(copiedArray_1, lenLR + lenRL, copiedArray_2, lenLR + lenRL, lenDU);
      System.arraycopy(copiedArray_1, lenLR + lenRL + lenDU, copiedArray_2, lenLR + lenRL + lenDU, lenUD);

      redrawAllConnections();
   }
   else if (undoType == "changeAllStageData")
   {     
      final int lenAllEllipseData = NUM_ELLIPSES * 3;
      int lenLR = lrProbs.length;
      int lenRL = rlProbs.length;
      int lenDU = duProbs.length;
      int lenUD = udProbs.length;

      byte[] copiedArray_1 = copyEverything();
      byte[] copiedArray_2 = (byte[]) optionalObject;
      
      System.arraycopy(copiedArray_2, 0, stepVal1, 0, NUM_ELLIPSES);
      System.arraycopy(copiedArray_2, NUM_ELLIPSES, stepVal2, 0, NUM_ELLIPSES);
      System.arraycopy(copiedArray_2, NUM_ELLIPSES * 2, triggers, 0, NUM_ELLIPSES);
      System.arraycopy(copiedArray_2, lenAllEllipseData, lrProbs, 0, lenLR);
      System.arraycopy(copiedArray_2, lenAllEllipseData + lenLR, rlProbs, 0, lenRL); 
      System.arraycopy(copiedArray_2, lenAllEllipseData + lenLR + lenRL, duProbs, 0, lenDU);
      System.arraycopy(copiedArray_2, lenAllEllipseData + lenLR + lenRL + lenDU, udProbs, 0, lenUD);

      System.arraycopy(copiedArray_1, 0, copiedArray_2, 0, NUM_ELLIPSES);
      System.arraycopy(copiedArray_1, NUM_ELLIPSES, copiedArray_2, NUM_ELLIPSES, NUM_ELLIPSES);
      System.arraycopy(copiedArray_1, NUM_ELLIPSES * 2, copiedArray_2, NUM_ELLIPSES * 2, NUM_ELLIPSES);
      System.arraycopy(copiedArray_1, lenAllEllipseData, copiedArray_2, 
                                      lenAllEllipseData, lenLR);
      System.arraycopy(copiedArray_1, lenAllEllipseData + lenLR, copiedArray_2, 
                                      lenAllEllipseData + lenLR, lenRL); 
      System.arraycopy(copiedArray_1, lenAllEllipseData + lenLR + lenRL, copiedArray_2, 
                                      lenAllEllipseData + lenLR + lenRL, lenDU);
      System.arraycopy(copiedArray_1, lenAllEllipseData + lenLR + lenRL + lenDU, copiedArray_2, 
                                      lenAllEllipseData + lenLR + lenRL + lenDU, lenUD);

      prepareOutvals();
      redrawAllConnections();
      redrawAllEllipses();
   }



   //[/user-OnUndoRedo]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformation()

//  Gets called when the module's state gets saved, typically when the user saves a preset with
//  this module in it. Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformation()
{
   //[user-GetStateInformation]   Add your own code here

   final int LEN_ELLIPSES_BLOCK = NUM_ELLIPSES * 3;

   byte[] saveArray = new byte[NUM_GLOBALS + LEN_ELLIPSES_BLOCK + NUM_LADDERS * 2 + NUM_BRIDGES * 2];

   saveArray[0] = selectedEllipse;
   saveArray[1] = startEllipse;
   saveArray[2] = entryMode;
   saveArray[3] = randomizeParam;
   saveArray[4] = MySelector.getSelectedSceneNumber();
   
   for (int i = 0; i < 8; i++)
   {
      saveArray[5 + i] = MySelector.getSceneValue(i);
   }
   
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      saveArray[i + NUM_GLOBALS]                      = stepVal1[i];
      saveArray[i + NUM_GLOBALS + NUM_ELLIPSES]       = stepVal2[i];
      saveArray[i + NUM_GLOBALS + NUM_ELLIPSES * 2]   = triggers[i];
   }
   
   int offset = NUM_GLOBALS + LEN_ELLIPSES_BLOCK;
   
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      saveArray[i + offset]               = duProbs[i];
      saveArray[i + offset + NUM_LADDERS] = udProbs[i];
   }

   offset += NUM_LADDERS * 2;

   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      saveArray[i + offset]                 = lrProbs[i];
      saveArray[i + offset + NUM_BRIDGES]   = rlProbs[i];
   }

   return saveArray;

   //[/user-GetStateInformation]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformation(byte[] stateInfo)

//  Gets called when this module's state is getting restored, typically when a user opens a preset with
//  this module in it. The stateInfo parameter will contain whatever custom data you stored in GetStateInformation().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformation(byte[] stateInfo)
{
   //[user-SetStateInformation]   Add your own code here


   if (stateInfo.length >= NUM_GLOBALS)
   {
      selectedEllipse = (byte) Math.max(0, Math.min(NUM_ELLIPSES - 1, stateInfo[0]));
   
      if (selectedEllipse >= 0 && selectedEllipse < NUM_ELLIPSES)
      {
         ellipses[selectedEllipse].SetBorderSize( 2 );
         ellipses[selectedEllipse].SetBorderColor( YELLOW );
      }
      else
      {
         selectedEllipse = -1;
      }

      startEllipse = (byte) Math.max(0, Math.min(NUM_ELLIPSES - 1, stateInfo[1]));

      entryMode = (byte) Math.max(0, Math.min(5, stateInfo[2]));
      printEntryMode(entryMode);
   
      randomizeParam = (byte) Math.max(0, Math.min(100, stateInfo[3]));
      
      MySelector.setSelectedSceneNumber(stateInfo[4]);
   
      for (int i = 0; i < 8; i++)
      {
         MySelector.setSceneValue(i, stateInfo[5 + i]);
      }

   }
   else
   {
      startEllipse = 0;
      selectedEllipse = 0;
      entryMode = 0;
      randomizeParam = 0;
      
      MySelector.init();
   }
   
   adjustSceneSelection();
   
   final int LEN_ELLIPSES_BLOCK = NUM_ELLIPSES * 3;

   if (stateInfo.length == (NUM_GLOBALS + LEN_ELLIPSES_BLOCK + 2 * NUM_LADDERS + 2 * NUM_BRIDGES) )
   {
      int offset = NUM_GLOBALS;
      
      for (int i = 0; i < NUM_ELLIPSES; i++)
      {
         stepVal1[i] = (byte) Math.max(0, Math.min(NUM_PITCHES, stateInfo[i + offset]));
         stepVal2[i] = (byte) Math.max(0, Math.min(127, stateInfo[i + offset + NUM_ELLIPSES]));
         triggers[i] = (byte) Math.max(0, Math.min(1, stateInfo[i + offset + NUM_ELLIPSES * 2]));         
         drawEllipse(i);
      }
      
      prepareOutvals();

      offset += LEN_ELLIPSES_BLOCK;
      
      for (int i = 0; i < NUM_LADDERS; i++)
      {
         duProbs[i]  = (byte) Math.max(0, Math.min(MAX_PROB, stateInfo[i + offset]));
         udProbs[i]  = (byte) Math.max(0, Math.min(MAX_PROB, stateInfo[i + offset + NUM_LADDERS]));
         byte prob1 = duProbs[i]; 
         byte prob2 = udProbs[i]; 
         setArrowColor(duLines[i], prob1 );
         setArrowColor(udLines[i], prob2 );
      }
      
      offset += NUM_LADDERS * 2;
      
      for (int i = 0; i < NUM_BRIDGES; i++)
      {
         lrProbs[i] = (byte) Math.max(0, Math.min(MAX_PROB, stateInfo[i + offset]));
         rlProbs[i] = (byte) Math.max(0, Math.min(MAX_PROB, stateInfo[i + offset + NUM_BRIDGES]));
         byte prob1 = lrProbs[i]; 
         byte prob2 = rlProbs[i]; 
         setArrowColor(lrLines[i], prob1 );
         setArrowColor(rlLines[i], prob2 );
      }
   }
   else
   {      
      init();
   }


   //[/user-SetStateInformation]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformationForVariations()

//  Gets called when a user saves a variation with this module in it.
//  Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformationForVariations()
{
   //[user-GetStateInformationForVariations]   Add your own code here



   return GetStateInformation();
   //[/user-GetStateInformationForVariations]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformationForVariations(byte[] stateInfo)

//  Gets called when a user loads a variation with this module in it.
//  The stateInfo parameter will contain whatever custom data you stored in GetStateInformationForVariations().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformationForVariations(byte[] stateInfo)
{
   //[user-SetStateInformationForVariations]   Add your own code here
   SetStateInformation(stateInfo);



   //[/user-SetStateInformationForVariations]
}


// Auto-generated variables
private VoltageLine duLine11;
private VoltageLine duLine12;
private VoltageLine udLine12;
private VoltageToggle midiLearnToggle;
private VoltageLine udLine13;
private VoltageLine udLine14;
private VoltageLine udLine15;
private VoltageKnob dataKnob;
private VoltageAudioJack resetJack;
private VoltageAudioJack clockJack;
private VoltageLabel textLabelClock_2;
private VoltageLED inClockLED;
private VoltageButton resetButton;
private VoltageLabel textLabelClock_1;
private VoltageLabel textLabelClock;
private VoltageAudioJack sceneSelectJack;
private VoltageLabel textLabelCV5;
private VoltageLabel textLabelCV2;
private VoltageLabel textLabelCV7;
private VoltageAudioJack outputJack3;
private VoltageAudioJack outputJack2;
private VoltageAudioJack outputJack1;
private VoltageLabel modeDisplay;
private VoltageLabel dataDisplay;
private VoltageMidiJack midiInputJack;
private VoltageRectangle rectangle12;
private VoltageLabel menuLabel;
private VoltageLabel textLabelCV11;
private VoltageSwitch aporiaSwitch;
private VoltageLabel textLabelCV10;
private VoltageRectangle rectangle11;
private VoltageLabel textLabel15;
private VoltageLabel textLabel16;
private VoltageLabel textLabel14;
private VoltageLabel textLabel13;
private VoltageLabel textLabel12;
private VoltageLabel textLabel11;
private VoltageLabel textLabel10;
private VoltageLabel textLabel9;
private VoltageRectangle rectangle10;
private VoltageLine duLine21;
private VoltageLine duLine14;
private VoltageLine duLine15;
private VoltageRectangle sceneMarker8;
private VoltageRectangle sceneMarker7;
private VoltageRectangle sceneMarker6;
private VoltageRectangle sceneMarker5;
private VoltageRectangle sceneMarker4;
private VoltageRectangle sceneMarker3;
private VoltageRectangle sceneMarker2;
private VoltageLine duLine23;
private VoltageLine duLine22;
private VoltageLine duLine20;
private VoltageLine duLine19;
private VoltageLine duLine18;
private VoltageLine duLine17;
private VoltageLine duLine16;
private VoltageLine duLine24;
private VoltageLine duLine25;
private VoltageLine duLine26;
private VoltageLine duLine27;
private VoltageLine duLine28;
private VoltageLine duLine29;
private VoltageLine duLine30;
private VoltageLine duLine31;
private VoltageToggle sceneButton1;
private VoltageToggle sceneButton8;
private VoltageToggle sceneButton7;
private VoltageToggle sceneButton6;
private VoltageToggle sceneButton5;
private VoltageToggle sceneButton4;
private VoltageToggle sceneButton3;
private VoltageToggle sceneButton2;
private VoltageLabel textLabelCV6;
private VoltageButton setStartButton;
private VoltageLabel textLabelCV3;
private VoltageLabel textLabelCV4;
private VoltageLine udLine31;
private VoltageLine udLine30;
private VoltageLine udLine29;
private VoltageLine udLine27;
private VoltageLine udLine26;
private VoltageLine udLine25;
private VoltageLine udLine23;
private VoltageLine udLine22;
private VoltageLine udLine21;
private VoltageLine udLine20;
private VoltageLine udLine19;
private VoltageLine udLine18;
private VoltageLine udLine17;
private VoltageLine udLine11;
private VoltageLine udLine10;
private VoltageLine udLine9;
private VoltageLine udLine8;
private VoltageButton modeButtonMinus;
private VoltageButton modeButtonPlus;
private VoltageLine udLine2;
private VoltageLine udLine3;
private VoltageLine udLine1;
private VoltageLine udLine4;
private VoltageLine udLine5;
private VoltageLine udLine6;
private VoltageLine udLine7;
private VoltageLine udLine16;
private VoltageLine udLine24;
private VoltageLine udLine28;
private VoltageLine udLine0;
private VoltageRectangle sceneMarker1;
private VoltageRectangle rectangle3;
private VoltageRectangle rectangle5;
private VoltageRectangle rectangle9;
private VoltageRectangle rectangle19;
private VoltageLine duLine13;
private VoltageRectangle rectangle8;
private VoltageRectangle rectangle6;
private VoltageRectangle rectangle7;
private VoltageRectangle rectangle4;
private VoltageRectangle rectangle1;


//[user-code-and-variables]    Add your own variables and functions here

SceneSelector MySelector = new SceneSelector();

final Color YELLOW   = new Color( 255, 255, 0, 255 );
final Color GREEN    = new Color( 0, 255, 0, 255 );
final Color RED      = new Color( 255, 0, 0, 255 );

private final int RESET_SAMPLE_DISTANCE = 10000;
private boolean waitForReset = false;
private int reset_block = 0;
private double lastResetState = 0.0f;
private double lastPitch = 0.0f;

private boolean triggerIn = false;
private long timerNumber = 0;

private byte stepIndex = 0;
private byte lastStepIndex = 0;

private byte randomizeParam = 0;

private byte startEllipse = 0;
private byte nextStartEllipse = -1;
private byte oldStartEllipse = -1;
private byte selectedEllipse = 0;
private byte entryMode = 0;

private double lastCV2 = 0.0f;
private boolean triggering = false;

private Trigger clockTrigger = new Trigger(1000);
private GateProcessor MyGateProcessor = new GateProcessor();

private int lastMIDIPitch = -1;
private int lastMIDIVelo = 0;

private double amtRandomness = 0.0f;

private final byte NUM_GLOBALS  = 42;

private final byte NUM_ELLIPSES = 5 * 8; // = 40
private final byte NUM_BRIDGES  = 5 * 7; // = 35
private final byte NUM_LADDERS  = 8 * 4; // = 32

private VoltageEllipse[] ellipses = new VoltageEllipse[NUM_ELLIPSES];
private VoltageEllipse[] inner_ellipses = new VoltageEllipse[NUM_ELLIPSES];

private VoltageLine[] lrLines = new VoltageLine[NUM_BRIDGES];
private VoltageLine[] rlLines = new VoltageLine[NUM_BRIDGES];
private VoltageLine[] duLines = new VoltageLine[NUM_LADDERS];
private VoltageLine[] udLines = new VoltageLine[NUM_LADDERS];

private byte stepVal1[] = new byte[NUM_ELLIPSES];
private byte stepVal2[] = new byte[NUM_ELLIPSES];
private byte triggers[] = new byte[NUM_ELLIPSES];
private double outVal1[] = new double[NUM_ELLIPSES];
private double outVal2[] = new double[NUM_ELLIPSES];

private byte lrProbs[] = new byte[NUM_BRIDGES];
private byte rlProbs[] = new byte[NUM_BRIDGES];
private byte duProbs[] = new byte[NUM_LADDERS];
private byte udProbs[] = new byte[NUM_LADDERS];

private final byte MAX_PROB = 4;

/* private byte[][] connectionTemplate_00 = {
         {
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
         },
         {
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0
         }
      }; */

private byte[][] connectionTemplate_00 = {
         {
            2,    2,    2,    2,    2,    2,    2,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4
         },
         {
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4
         }
      };

private byte[][] connectionTemplate_01 = {
         {
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    0,
            0,    4,    4,    4,    4,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    4,    4,    4,    4,    4,    0,
            4,    4,    4,    4,    4,    4,    4
         },
         {
            0,    0,    0,    0,    0,    0,    0,    0,
            4,    0,    0,    0,    0,    0,    0,    0,
            4,    4,    0,    0,    0,    0,    0,    0,
            4,    0,    0,    0,    0,    0,    0,    0,
         },
         {
            0,    0,    0,    0,    0,    0,    0,    4,
            0,    0,    0,    0,    0,    0,    4,    4,
            0,    0,    0,    0,    0,    0,    4,    4,
            0,    0,    0,    0,    0,    0,    0,    4
         }
      };

private byte[][] connectionTemplate_02 = {
         {
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3
         },
         {
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3,
            3,    2,    1,    0,    1,    2,    3
         },
         {
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4
         },
         {
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4,
            4,    3,    2,    0,    0,    2,    3,    4
         }
      };

private byte[][] connectionTemplate_03 = {
         {
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2
         },
         {
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2
         },
         {
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3
         },
         {
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3
         }
      };
      
private byte[][] connectionTemplate_04 = {
         {
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4
         },
         {
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4
         },
         {
            4,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    4,
            4,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    4,
         },
         {
            4,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    4,
            4,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    4
         }
      };
      
private byte[][] connectionTemplate_05 = {
         {
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1
         },
         {
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1,
            1,    2,    3,    4,    3,    2,    1
         },
         {
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1
         },
         {
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1,
            1,    2,    3,    4,    4,    3,    2,    1
         }
      };
      
private byte[][] connectionTemplate_06 = {
         {
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1
         },
         {
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1,
            1,    1,    1,    1,    1,    1,    1
         },
         {
            2,    2,    2,    2,    2,    2,    2,    2,
            2,    2,    2,    2,    2,    2,    2,    2,
            3,    3,    3,    3,    3,    3,    3,    3,
            3,    3,    3,    3,    3,    3,    3,    3,
         },
         {
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,    4
         }
      };
      
private byte[][] connectionTemplate_07 = {
         {
            0,    4,    0,    4,    0,    4,    0,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    4,    4,    4,    4,    4,    4,
            4,    0,    4,    0,    4,    0,    4
         },
         {
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0
         },
         {
            0,    4,    0,    4,    0,    4,    0,    4,
            0,    3,    0,    3,    0,    3,    0,    4,
            0,    3,    0,    3,    0,    3,    0,    4,
            0,    4,    0,    4,    0,    4,    0,    4
         },
         {
            4,    0,    4,    0,    4,    0,    4,    0,
            3,    0,    3,    0,    3,    0,    3,    0,
            3,    0,    3,    0,    3,    0,    3,    0,
            4,    0,    4,    0,    4,    0,    4,    0,
         }

      };

private byte[][] connectionTemplate_08 = {
         {
            2,    2,    0,    1,    1,    2,    2,
            3,    4,    1,    1,    1,    3,    4,    
            2,    2,    1,    1,    1,    2,    2,
            1,    1,    1,    1,    1,    1,    1,    
            1,    1,    1,    1,    1,    1,    1
         },
         {
            2,    2,    1,    1,    1,    2,    2,
            4,    3,    1,    1,    1,    4,    3,    
            2,    2,    1,    1,    1,    2,    2,
            1,    1,    1,    1,    1,    1,    1,    
            1,    1,    1,    1,    1,    1,    1,
         },
         {
            2,    4,    2,    1,    1,    2,    4,    2,
            2,    3,    2,    1,    1,    2,    3,    2,
            1,    4,    1,    1,    1,    1,    4,    1,
            1,    3,    1,    1,    1,    1,    3,    1,
         },
         {
            2,    3,    2,    1,    1,    2,    3,    2,
            2,    4,    2,    1,    1,    2,    4,    2,
            1,    3,    1,    1,    1,    1,    3,    1,
            1,    4,    1,    1,    1,    1,    4,    1
         }
      };
      
private byte[][] connectionTemplate_09 = {
         {
            4,    4,    4,    0,    4,    4,    4,
            0,    0,    0,    0,    0,    0,    0,
            1,    1,    1,    1,    1,    1,    1,
            4,    4,    4,    0,    4,    4,    4,
            0,    0,    0,    0,    0,    0,    0,
         },
         {
            0,    0,    0,    0,    0,    0,    0,
            4,    4,    4,    0,    4,    4,    4,
            1,    1,    1,    1,    1,    1,    1,
            0,    0,    0,    0,    0,    0,    0,
            4,    4,    4,    0,    4,    4,    4,
         },
         {
            4,    0,    0,    0,    4,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            4,    0,    0,    0,    4,    0,    0,    0,
         },
         {
            0,    0,    0,    4,    0,    0,    0,    4,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    0,    0,    0,    0,    0,
            0,    0,    0,    4,    0,    0,    0,    4,
         }
      };
      
// -------------------------------------------------------------------------------------------

private void init()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      stepVal1[i] = 32;
      stepVal2[i] = 127;
      triggers[i] = 1;
      outVal1[i] = 32 / 12.0f;
      outVal2[i] = 127 * (5.0f / 127.0f);
      drawEllipse(i);
   }      
      
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      duProbs[i] = MAX_PROB;
      udProbs[i] = MAX_PROB;
   }      
      
   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      lrProbs[i] = MAX_PROB;
      rlProbs[i] = MAX_PROB;
   }
   
   redrawAllConnections();
}

private void initRandomized()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      stepVal1[i] = (byte) (NUM_PITCHES * Values.FastRandom());
      stepVal2[i] = (byte) (127 * Values.FastRandom());
      triggers[i] = (byte) 1;
      outVal1[i] = stepVal1[i] / 12.0f;
      outVal2[i] = stepVal2[i] * (5.0f / 127.0f);
      drawEllipse(i);
   }      
      
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      duProbs[i] = (byte) (MAX_PROB * Values.FastRandom());
      udProbs[i] = (byte) (MAX_PROB * Values.FastRandom());
   }      
      
   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      lrProbs[i] = (byte) (MAX_PROB * Values.FastRandom());
      rlProbs[i] = (byte) (MAX_PROB * Values.FastRandom());
   }
   
   redrawAllConnections();
}

// -------------------------------------------------------------------------------------------

private int[][] possiblePaths = new int[NUM_ELLIPSES][4];

private void calculatePossiblePaths()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      int row     = i / 8;                     
      int column  = i % 8;

      int bridgeIndexEast  = ((i + 1) % 8) == 0  ? -1 : row * 7 + column;
      int bridgeIndexSouth = (i >= 32)           ? -1 : row * 8 + column;
      int bridgeIndexWest  = ((i % 8) == 0)      ? -1 : row * 7 + column - 1;
      int bridgeIndexNorth = (i < 8)             ? -1 : (row - 1) * 8 + column;
      
      possiblePaths[i][0] = bridgeIndexEast;
      possiblePaths[i][1] = bridgeIndexSouth;
      possiblePaths[i][2] = bridgeIndexWest;
      possiblePaths[i][3] = bridgeIndexNorth;
   }
}

private boolean isPossiblePath(int index, int direction)
{   
   if (index < 0 || index >= NUM_ELLIPSES) return false;

   switch (direction)
   {
      case 0: // East
      int bridgeIndexEast  = possiblePaths[index][0];
      return bridgeIndexEast >= 0; 
      
      case 1: // South
      int bridgeIndexSouth = possiblePaths[index][1];
      return bridgeIndexSouth >= 0; 
      
      case 2: // West
      int bridgeIndexWest  = possiblePaths[index][2];
      return bridgeIndexWest >= 0; 

      case 3: // North
      int bridgeIndexNorth = possiblePaths[index][3];
      return bridgeIndexNorth >= 0; 
   }
         
   return false;
}

// -------------------------------------------------------------------------------------------

private boolean checkTrigger(int num)
{         
   return triggers[num] > 0;
}

// -------------------------------------------------------------------------------------------

private void prepareOutvals()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      double dVal1 = (double) stepVal1[i]; 
      outVal1[i] = dVal1 / 12.0f;
      double dVal2 = (double) stepVal2[i]; 
      outVal2[i] = dVal2 * (5.0f / 127.0f);
   }
}

// -------------------------------------------------------------------------------------------


private void setArrowColor(VoltageLine l, int prob)
{
   double lProb = Math.sqrt(0.25f * prob);

   int r = (int) (lProb * 176); 

   lProb = Math.sqrt(0.25f * prob);
   int g = (int) (lProb * 175); 

   lProb = Math.sqrt(0.25f * prob);
   int b = (int) (lProb * 205); 

   int alpha = prob == 0 ? 0 : 255;
   
   l.SetLineColor( new Color( r, g, b, alpha ) );
}

private final Color start_and_selected_color = new Color( 255, 255, 0, 255 );
private final Color selected_color = new Color( 255, 255, 0, 255 );
private final Color start_color = new Color( 225, 200, 255, 255 );
private final Color plain_color = new Color( 255, 255, 255, 255 );

final int START_ELLIPSE_SIZE = 4;

private void drawEllipseBorder(int num)
{
   if (num == selectedEllipse)
   {
      if (num == startEllipse)
      {
         ellipses[num].SetBorderSize( START_ELLIPSE_SIZE );   
         ellipses[num].SetBorderColor( start_and_selected_color );                  
      }
      else
      {
         ellipses[num].SetBorderSize( 2 );
         ellipses[num].SetBorderColor( selected_color );                  
      }                     
   }
   else
   {
      if (num == startEllipse)
      {
         ellipses[num].SetBorderSize( START_ELLIPSE_SIZE );                     
         ellipses[num].SetBorderColor( start_color );
      }
      else
      {
         ellipses[num].SetBorderSize( 1 );                     
         ellipses[num].SetBorderColor( plain_color );
      }
   }
}   

private void redrawAllBorders()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      drawEllipseBorder(i);
   }
}

private void drawEllipse(int num)
{
   int rad_min = 7 - (int) (triggers[num] * 7.0f);

   inner_ellipses[num].SetPosition( ellipsePosX[num] + rad_min, ellipsePosY[num] + rad_min );

   int rad_min_m_2 = rad_min * 2;  
   inner_ellipses[num].SetSize( 24 - rad_min_m_2, 24 - rad_min_m_2 );
  
   int bValue = (int) ((127 - stepVal2[num]) * 1.9);
   
   final int maxpitchm2 = NUM_PITCHES * 2;
   
   if (stepVal1[num] < NUM_PITCHES)
   {
      int stepm2 = stepVal1[num] * 2; 
      int rValue = stepm2;
      int gValue = maxpitchm2 - stepm2;

      inner_ellipses[num].SetEllipseColor( new Color( rValue, gValue, bValue, 255 ) );
   }
   else
   {
      inner_ellipses[num].SetEllipseColor( new Color( 0, 0, bValue, 255 ) );
   }
   
   drawEllipseBorder(num);
}

private void redrawAllEllipses()
{
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      drawEllipse(i);
   }
   printEllipseData(selectedEllipse);
}

private final int NUM_ENTRY_MODES = 7;

private void printEntryMode(int mode)
{
   if (mode < 0 || mode >= NUM_ENTRY_MODES)
   {
      return;
   }

   String[] options = {
               
      "Pitch", "CV 2", "Trigger", "East", "South", "West", "North"
      
      };
   
   modeDisplay.SetText( options[mode] );
}

private final String[] pitchNames = 
   {                     "C1", "C#1", "D1", "D#1", "E1", "F1", "F#1", "G1", "G#1", 
      "A1", "A#1", "B1", "C2", "C#2", "D2", "D#2", "E2", "F2", "F#2", "G2", "G#2",
      "A2", "A#2", "B2", "C3", "C#3", "D3", "D#3", "E3", "F3", "F#3", "G3", "G#3",
      "A3", "A#3", "B3", "C4", "C#4", "D4", "D#4", "E4", "F4", "F#4", "G4", "G#4",
      "A4", "A#4", "B4", "C5", "C#5", "D5", "D#5", "E5", "F5", "F#5", "G5", "G#5",
      "A5", "A#5", "B5", "C6" 
   };
      
private final int NUM_PITCHES = pitchNames.length;

private void printPitchName(int pitch)
{
   if (pitch < 0 || pitch > NUM_PITCHES)
   {
      return;
   }
   
   if (pitch == NUM_PITCHES) 
   {
      dataDisplay.SetText( "keep" );
   }
   else
   {
      dataDisplay.SetText( pitchNames[pitch] );
   }
}

private final String[] probNames = 
   {  "never", "seldom", "sometimes", "often", "always" };


private void printProbability(int prob)
{
   if (prob < 0 || prob > MAX_PROB)
   {
      return;
   }
   
   dataDisplay.SetText( probNames[prob] );
}

enum directions { EAST, SOUTH, WEST, NORTH }
directions lastDirection = directions.EAST; 

private void printEllipseData(int num)
{
   if ((num < 0) || (num >= NUM_ELLIPSES))
   {
      return;
   }
   
   final float oned120 =  1.0f / 120.0f;
   final float oned127 =  1.0f / 127.0f;

   int bridgeIndex;

   switch (entryMode)
   {
      case 0:
      byte pitchVal = stepVal1[num];
      printPitchName(pitchVal);
      dataKnob.SetValueNoNotification((double) pitchVal / NUM_PITCHES, true);
      break;

      case 1:
      byte velVal = stepVal2[num];
      dataDisplay.SetText( " " + velVal + " ");
      dataKnob.SetValueNoNotification((double) velVal * oned127, true);
      break;

      case 2:
      byte triggerVal = triggers[num];
      if (triggerVal > 0)
      {
         dataDisplay.SetText( " on ");
      }
      else
      {
         dataDisplay.SetText( " off " );
      }
      dataKnob.SetValueNoNotification((double) triggerVal, true);
      break;
      
      case 3: // East ...                  
      bridgeIndex = possiblePaths[num][0];
      if (bridgeIndex < 0)
      {
         dataDisplay.SetText( "---");
         dataKnob.SetValueNoNotification(0.5f, true);
      }
      else
      {
         byte probVal = lrProbs[bridgeIndex];
         printProbability(probVal);
         dataKnob.SetValueNoNotification((double) probVal / MAX_PROB, true);
      }
      break;                 
      
      case 4: // South ...
      bridgeIndex = possiblePaths[num][1];
      if (bridgeIndex < 0)      
      {
         dataDisplay.SetText( "---");
         dataKnob.SetValueNoNotification(0.5, true);
      }
      else
      {
         byte probVal = udProbs[bridgeIndex];
         printProbability(probVal);
         dataKnob.SetValueNoNotification((double) probVal / MAX_PROB, true);
      }
      break;
      
      case 5: // West ...
      bridgeIndex = possiblePaths[num][2];
      if (bridgeIndex < 0)
      {
         dataDisplay.SetText( "---");
         dataKnob.SetValueNoNotification(0.5, true);
      }
      else
      {
         byte probVal = rlProbs[bridgeIndex];
         printProbability(probVal);
         dataKnob.SetValueNoNotification((double) probVal / MAX_PROB, true);
      }
      break;

      case 6: // North
      bridgeIndex = possiblePaths[num][3];
      if (bridgeIndex < 0)
      {
         dataDisplay.SetText( "---");
         dataKnob.SetValueNoNotification(0.5, true);
      }
      else
      {
         byte probVal = duProbs[bridgeIndex];
         printProbability(probVal);
         dataKnob.SetValueNoNotification((double) probVal / MAX_PROB, true);
      }
      break;

   }
}

private void redrawAllConnections()
{
   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      byte prob1 = lrProbs[i]; 
      byte prob2 = rlProbs[i];          
      setArrowColor(lrLines[i], prob1 );
      setArrowColor(rlLines[i], prob2 );
   }

   for (int i = 0; i < NUM_LADDERS; i++)
   {
      byte prob1 = udProbs[i]; 
      byte prob2 = duProbs[i]; 
      setArrowColor(udLines[i], prob1 );
      setArrowColor(duLines[i], prob2 );
   }
}

private void enableAllBridges()
{
   byte[] old_Probablities = copyProbabilities();

   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      byte prob1 = lrProbs[i] = MAX_PROB; 
      byte prob2 = rlProbs[i] = MAX_PROB; 
      setArrowColor(lrLines[i], prob1 );
      setArrowColor(rlLines[i], prob2 );
   }
                     
   byte[] new_Probablities = copyProbabilities();
   CreateUndoNode("changeProbabilities", "Change Probabilities", old_Probablities, new_Probablities);
}

private void enableAllLadders()
{
   byte[] old_Probablities = copyProbabilities();
   
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      byte prob1 = udProbs[i] = MAX_PROB; 
      byte prob2 = duProbs[i] = MAX_PROB; 
      setArrowColor(udLines[i], prob1 );
      setArrowColor(duLines[i], prob2 );
   }
                     
   byte[] new_Probablities = copyProbabilities();
   CreateUndoNode("changeProbabilities", "Change Probabilities", old_Probablities, new_Probablities);
}

private void disableAllBridges()
{
   byte[] old_Probablities = copyProbabilities();

   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      byte prob1 = lrProbs[i] = 0; 
      byte prob2 = rlProbs[i] = 0; 
      setArrowColor(lrLines[i], prob1 );
      setArrowColor(rlLines[i], prob2 );
   }
                     
   byte[] new_Probablities = copyProbabilities();
   CreateUndoNode("changeProbabilities", "Change Probabilities", old_Probablities, new_Probablities);
}

private void disableAllLadders()
{
   byte[] old_Probablities = copyProbabilities();
   
   for (int i = 0; i < NUM_LADDERS; i++)
   {
      byte prob1 = udProbs[i] = 0; 
      byte prob2 = duProbs[i] = 0; 
      setArrowColor(udLines[i], prob1 );
      setArrowColor(duLines[i], prob2 );
   }
                     
   byte[] new_Probablities = copyProbabilities();
   CreateUndoNode("changeProbabilities", "Change Probabilities", old_Probablities, new_Probablities);
}

static final int[][] heptamodes = { { 0, 2, 4, 5, 7, 9, 11, 12 },
                                    { 0, 2, 3, 5, 7, 9, 10, 12 },
                                    { 0, 1, 3, 5, 7, 8, 10, 12 },
                                    { 0, 2, 4, 6, 7, 9, 11, 12 },
                                    { 0, 2, 4, 5, 7, 9, 10, 12 },
                                    { 0, 2, 3, 5, 7, 8, 10, 12 },
                                    { 0, 1, 4, 5, 7, 8, 11, 12 },
                                    { 0, 2, 3, 6, 7, 8, 11, 12 },
                                    { 0, 1, 4, 6, 7, 8, 11, 12 },
                                    { 0, 1, 4, 6, 7, 9, 11, 12 },
                                    { 0, 1, 3, 6, 7, 8, 11, 12 }
                                  };


private byte[] copyTuning()
{
   int len = stepVal1.length;
   byte[] copiedArray = new byte[len];
   System.arraycopy(stepVal1, 0, copiedArray, 0, len);
   return copiedArray;
}

private byte[] copyCV2()
{
   int len = stepVal2.length;
   byte[] copiedArray = new byte[len];
   System.arraycopy(stepVal2, 0, copiedArray, 0, len);
   return copiedArray;
}

private byte[] copyTriggers()
{
   int len = triggers.length;
   byte[] copiedArray = new byte[len];
   System.arraycopy(triggers, 0, copiedArray, 0, len);
   return copiedArray;
}

private byte[] copyProbabilities()
{
   int lenLR = lrProbs.length;
   int lenRL = rlProbs.length;
   int lenDU = duProbs.length;
   int lenUD = udProbs.length;
   byte[] copiedArray = new byte[lenLR + lenRL + lenDU + lenUD];
   System.arraycopy(lrProbs, 0, copiedArray, 0, lenLR);
   System.arraycopy(rlProbs, 0, copiedArray, lenLR, lenRL);
   System.arraycopy(duProbs, 0, copiedArray, lenLR + lenRL, lenDU);
   System.arraycopy(udProbs, 0, copiedArray, lenLR + lenRL + lenDU, lenUD);
   return copiedArray;
}

private byte[] copyEverything()
{
   final int lenAllEllipseData = NUM_ELLIPSES * 3;
   int lenLR = lrProbs.length;
   int lenRL = rlProbs.length;
   int lenDU = duProbs.length;
   int lenUD = udProbs.length;
   byte[] copiedArray = new byte[lenAllEllipseData + lenLR + lenRL + lenDU + lenUD];
   System.arraycopy(stepVal1, 0, copiedArray, 0, NUM_ELLIPSES);
   System.arraycopy(stepVal2, 0, copiedArray, NUM_ELLIPSES, NUM_ELLIPSES);
   System.arraycopy(triggers, 0, copiedArray, NUM_ELLIPSES * 2, NUM_ELLIPSES);
   System.arraycopy(lrProbs, 0, copiedArray, lenAllEllipseData, lenLR);
   System.arraycopy(rlProbs, 0, copiedArray, lenAllEllipseData + lenLR, lenRL);
   System.arraycopy(duProbs, 0, copiedArray, lenAllEllipseData + lenLR + lenRL, lenDU);
   System.arraycopy(udProbs, 0, copiedArray, lenAllEllipseData + lenLR + lenRL + lenDU, lenUD);
   return copiedArray;
}

private int searchMode(int mode, int pitchClass)
{
   for (int j = 0; j < 7; j++)
   {
      int modalPitch = heptamodes[mode][j];
      if (pitchClass <= modalPitch)
      {
         return modalPitch;
      } 
   }
   return 12;
}

private void tuneAllEllipses(int mode)
{
   byte[] old_tuning = copyTuning();
   
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      int pitchVal = stepVal1[i];
      int octave = pitchVal / 12;
      int pitchClass = pitchVal % 12;
      int modalPitch = searchMode(mode, pitchClass);
      int newPitch = octave * 12 + modalPitch;
      while ((newPitch + 12) >= NUM_PITCHES) newPitch -= 12;
      stepVal1[i] = (byte) newPitch;
      outVal1[i] = newPitch / 12.0f;
      drawEllipse(i);
   }
   
   byte[] new_tuning = copyTuning();
   CreateUndoNode("changeTuning", "Change Tuning", old_tuning, new_tuning);
   
}

private void tuneRow(int row, int mode, int direction)
{
   byte[] old_tuning = copyTuning();
   
   int rowBase = row * 8;
   int selected = selectedEllipse >= rowBase && selectedEllipse < rowBase + 8 ? selectedEllipse : rowBase;
   int startIndex = selected;
   int index = startIndex;
   int stopIndex = rowBase + 8;
   int base = stepVal1[index];
   if (base >= NUM_PITCHES) base = 36;
   while ((base + 12) >= NUM_PITCHES) base -= 12;
   if (direction == 0)
   {            
      for (int i = 0; i < 8; i++ )
      { 
         double dVal = base + (double) heptamodes[mode][i];
         stepVal1[index] = (byte) dVal;
         outVal1[index] = dVal / 12.0f;
         drawEllipse(index);
         index++;
         if (index >= stopIndex) index -= 8;
      }
   }
   else
   {
      for (int i = 0; i < 8; i++ )
      { 
         double dVal = base + (double) heptamodes[mode][7 - i];
         stepVal1[index] = (byte) dVal;
         outVal1[index] = dVal / 12.0f;
         drawEllipse(index);
         index++;
         if (index >= stopIndex) index -= 8;
      }
   }
   
   byte[] new_tuning = copyTuning();
   CreateUndoNode("changeTuning", "Change Tuning", old_tuning, new_tuning);
}

static final int[][] tetrachords = { { 0, 4, 7, 9,  12 },     // A6
                                     { 0, 4, 7, 11, 12 },     // Ama7
                                     { 0, 4, 7, 10, 12 },     // A7 
                                     { 0, 3, 7, 9,  12 },     // Ami6 
                                     { 0, 3, 7, 10, 12 },     // Ami7
                                     { 0, 3, 6, 10, 12 },     // Ami7(b5) 
                                     { 0, 3, 6, 9,  12 },     // A0 
                                     { 0, 3, 6, 11, 12 },     // A0(ma7) 
                                     { 0, 5, 7, 10, 12 },     // A7sus4
                                     { 0, 4, 6, 10, 12 },     // A7(b5)
                                     { 0, 4, 8, 10, 12 } };   // A+7

final int columnHeight = 8 * 5;

private void tuneColumn(int column, int mode, int direction)
{
   byte[] old_tuning = copyTuning();
   
   int columnBase = column;
   int selected = selectedEllipse % 8 == columnBase ? selectedEllipse : columnBase;
   int startIndex = selected;
   int index = startIndex;
   int stopIndex = columnBase + columnHeight;

   int base = stepVal1[index];
   if (base >= NUM_PITCHES) base = 36;
   while ((base + 12) >= NUM_PITCHES) base -= 12;
   if (direction == 0)
   {            
      for (int i = 0; i < 5; i++ )
      { 
         double dVal = base + (double) tetrachords[mode][i];
         stepVal1[index] = (byte) dVal;
         outVal1[index] = dVal / 12.0f;
         drawEllipse(index);
         index += 8;
         if (index >= stopIndex) index -= columnHeight;
      }
   }
   else
   {
      for (int i = 0; i < 5; i++ )
      { 
         double dVal = base + (double) tetrachords[mode][4 - i];
         stepVal1[index] = (byte) dVal;
         outVal1[index] = dVal / 12.0f;
         drawEllipse(index);
         index += 8;
         if (index >= stopIndex) index -= columnHeight;
      }
   }
   
   byte[] new_tuning = copyTuning();
   CreateUndoNode("changeTuning", "Change Tuning", old_tuning, new_tuning);
}

/* -------------------------------------------------------------------- */

private void doLearning()
{
   if (selectedEllipse < 0 || selectedEllipse >= NUM_ELLIPSES) return;
   if (lastMIDIPitch < 0) return;
   
   int newTuning = lastMIDIPitch - 36;
   while (newTuning < 0) newTuning += 12;
   while (newTuning >= NUM_PITCHES) newTuning -= 12;
   stepVal1[selectedEllipse] = (byte) newTuning;
   stepVal2[selectedEllipse] = (byte) lastMIDIVelo;

   prepareOutvals();
   redrawAllEllipses();
   printEllipseData(selectedEllipse);            
}


private void transposeSelected(int distance)
{
   byte[] old_tuning = copyTuning();
   
   if (selectedEllipse < 0 || selectedEllipse >= NUM_ELLIPSES) return;
   int pitchVal = stepVal1[selectedEllipse];
   if (pitchVal < NUM_PITCHES)
   {
      int newTuning = pitchVal + distance;
      while (newTuning < 0) newTuning += 12;
      while (newTuning >= NUM_PITCHES) newTuning -= 12;
      stepVal1[selectedEllipse] = (byte) newTuning;
   }

   prepareOutvals();
   redrawAllEllipses();
   printEllipseData(selectedEllipse);            

   byte[] new_tuning = copyTuning();
   CreateUndoNode("changeTuning", "Change Tuning", old_tuning, new_tuning);
}

private void transposeEverything(int distance)
{
   byte[] old_tuning = copyTuning();
   
   for (int i = 0; i < NUM_ELLIPSES; i++)
   {
      int pitchVal = stepVal1[i];
      if (pitchVal < NUM_PITCHES)
      {
         int newTuning = pitchVal + distance;
         while (newTuning < 0) newTuning += 12;
         while (newTuning >= NUM_PITCHES) newTuning -= 12;
         stepVal1[i] = (byte) newTuning;
      }
   } 

   prepareOutvals();
   redrawAllEllipses();
   printEllipseData(selectedEllipse);            

   byte[] new_tuning = copyTuning();
   CreateUndoNode("changeTuning", "Change Tuning", old_tuning, new_tuning);
}

/* -------------------------------------------------------------------- */

private void prolongSelectedNote(int num, int direction)
{
   if (num >= 0 && num < NUM_ELLIPSES)
   {
      byte[] old_data = copyEverything();
      
      if (isPossiblePath(num, direction))
      {
         int previousCV2 = stepVal2[num];

         int Row, Column, bridgeIndex, ladderIndex = 0;
         
         int nextIndex = 0;
         switch (direction)
         {
            case 0: 
            Row     = num / 8;                     
            Column  = num % 8;
            bridgeIndex = Row * 7 + Column;
            lrProbs[bridgeIndex] = MAX_PROB;
            nextIndex = num + 1; 
            break;
            case 1: 
            Row     = num / 8;                     
            Column  = num % 8;
            ladderIndex = Row * 8 + Column;
            udProbs[ladderIndex] = MAX_PROB;
            nextIndex = num + 8; 
            break;
            case 2: 
            nextIndex = num - 1; 
            Row     = nextIndex / 8;                    
            Column  = nextIndex % 8;                  
            bridgeIndex = Row * 7 + Column;
            rlProbs[bridgeIndex] = MAX_PROB;
            break;
            case 3: 
            nextIndex = num - 8; 
            Row     = nextIndex / 8;                 
            Column  = nextIndex % 8;
            ladderIndex = Row * 8 + Column;       
            duProbs[ladderIndex] = MAX_PROB;
            break;
         }
         
         stepVal1[nextIndex] = (byte) NUM_PITCHES;
         stepVal2[nextIndex] = (byte) previousCV2;
         triggers[nextIndex] = 0;
      }

      prepareOutvals();
      redrawAllConnections();
      redrawAllEllipses();
      printEllipseData(selectedEllipse);

      byte[] new_data = copyEverything();
      CreateUndoNode("changeAllStageData", "Change All Stage Data", old_data, new_data);
   }
}


/* -------------------------------------------------------------------- */


private int[] ellipsePosX = new int[NUM_ELLIPSES];
private int[] ellipsePosY = new int[NUM_ELLIPSES];

private VoltageEllipse newEllipse(int index, int x, int y, String name)
{
   ellipsePosX[index] = x;
   ellipsePosY[index] = y;
   VoltageEllipse e = new VoltageEllipse( name, name, this );
   AddComponent( e );
   e.SetWantsMouseNotifications( true );
   e.SetPosition( x, y );
   e.SetSize( 24, 24 );
   e.SetEllipseColor( new Color( 64, 64, 64, 127 ) );
   e.SetBorderColor( new Color( 255, 255, 255, 255 ) );
   e.SetBorderSize( 1 );
   e.SetZOrder(90);
   return e;
}

private VoltageEllipse newInnerEllipse(int x, int y, String name)
{
   VoltageEllipse e = new VoltageEllipse( name, name, this );
   AddComponent( e );
   e.SetWantsMouseNotifications( false );
   e.SetPosition( x + 1, y + 1 );
   e.SetSize( 22, 22 );
   e.SetEllipseColor( new Color( 60, 124, 72, 255 ) );
   e.SetBorderColor( new Color( 255, 255, 255, 255 ) );
   e.SetBorderSize( 0 );
   e.SetZOrder(80);
   return e;
}

private VoltageLine newLRLine(int x, int y, String name)
{
   VoltageLine l = new VoltageLine( name, name, this );
   AddComponent( l );
   l.SetWantsMouseNotifications( true );
   l.SetLineColor( new Color( 176, 175, 205, 255 ) );
   l.SetLineWidth( (float)5 );
   l.SetStartPosition( x, y );
   l.SetEndPosition( x + 20, y );
   l.SetHasArrow( true );
   l.SetArrowWidth( (float)10 );
   l.SetArrowLength( (float)12 );
   l.SetZOrder(40);
   return l;
}

private VoltageLine newRLLine(int x, int y, String name)
{
   VoltageLine l = new VoltageLine( name, name, this );
   AddComponent( l );
   l.SetWantsMouseNotifications( true );
   l.SetLineColor( new Color( 176, 175, 205, 255 ) );
   l.SetLineWidth( (float)5 );
   l.SetStartPosition( x + 20, y );
   l.SetEndPosition( x, y );
   l.SetHasArrow( true );
   l.SetArrowWidth( (float)10 );
   l.SetArrowLength( (float)12 );
   l.SetZOrder(40);
   return l;
}

private VoltageLine newDULine(int x, int y, String name)
{
   VoltageLine l = new VoltageLine( name, name, this );
   AddComponent( l );
   l.SetWantsMouseNotifications( true );
   l.SetLineColor( new Color( 176, 175, 205, 255 ) );
   l.SetLineWidth( (float)5 );
   l.SetStartPosition( x, y + 20 );
   l.SetEndPosition( x, y );
   l.SetHasArrow( true );
   l.SetArrowWidth( (float)10 );
   l.SetArrowLength( (float)12 );
   l.SetZOrder(40);
   return l;
}

private void adjustSceneSelection()
{
   for (int i = 0; i < 8; i++)
   {
      if (MySelector.getSceneButtonValue(i) > 0.0f)
      {
         MySelector.setSelectedSceneNumber((byte) i);
         byte val = MySelector.getSelectedVal();
         if (val != startEllipse)
         {
            nextStartEllipse = val;
         }
         break;
      }
   }
}

/* ----------------------------------------- */

private void fillConnectionTemplate(byte[][] template)
{
   byte[] old_Probablities = copyProbabilities();

   for (int i = 0; i < NUM_BRIDGES; i++)
   {
      lrProbs[i] = template[0][i];
      rlProbs[i] = template[1][i];
   }

   for (int i = 0; i < NUM_LADDERS; i++)
   {
      duProbs[i] = template[2][i];
      udProbs[i] = template[3][i];
   }  
   
   byte[] new_Probablities = copyProbabilities();
   CreateUndoNode("changeProbabilities", "Change Probabilities", old_Probablities, new_Probablities);   
}

/* ----------------------------------------- */

private void changeEllipse(int index)
{
   if (selectedEllipse >= 0)
   {
      int oldEllipse = selectedEllipse;
      selectedEllipse = -1;
      drawEllipse(oldEllipse);
   }
   selectedEllipse = (byte) index;  
   drawEllipse(selectedEllipse);
   printEllipseData(selectedEllipse);
}

/* -----------------------------------------

param-block y = 202

clock block = 7, 233 - 90 (w: 83), 316
   clock jack: 15 40 XMid: 27.5
   label 
   res jack: xMid: 55
   res button: x: 57 w: 28

data block frame : 94, 244 - 274, ?
   w: 180 / 2 = 90
   data block left: 94, 244 - 182 ( -2) (w: 88), 316
   data block right: 184 (+2), 244 - 

scene start block: 94, 205 - 162, 238 (xMid: 128) 

title: w: 84

scene select block : 7, 323 - 274 (w: 267), 354 

jack block : 278, 202 - 324 (w: 46), ? (Xmid: 301) 

jack block jack: x: 288 y: 204 w: 25 (xMid = 300.5)
jack 1 : yMid = 216.5 
jack 3 : yMid = 336.5 --> total Ydistance = 120 
   x-distance jack label = 21
   knob: w: 12

45 3E 64

94 241

------------------------------------------ */



//[/user-code-and-variables]
}

 