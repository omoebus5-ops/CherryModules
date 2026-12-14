package com.makemoremoney.gatemodule;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here


import com.makemoremoney.gateframeworkclass.*;
import com.makemoremoney.dsputilitiesclass.*;
//[/user-imports]


public class DualGate extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

@SuppressWarnings("this-escape") 
public DualGate( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "DualGate", ModuleType.ModuleType_Utility, 3.6 );

   InitializeControls();


   canBeBypassed = false;
   SetSkin( "14fe5650f144431e9f72ccfcdb42fc4b" );
}

void InitializeControls()
{

   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( false );
   rectangle0.SetPosition( 0, 1 );
   rectangle0.SetSize( 257, 358 );
   rectangle0.SetRectangleColor( new Color( 52, 52, 47, 202 ) );
   rectangle0.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle0.SetBorderSize( 0 );
   rectangle0.SetCornerSize( 0 );

   rectangle4 = new VoltageRectangle( "rectangle4", "rectangle4", this );
   AddComponent( rectangle4 );
   rectangle4.SetWantsMouseNotifications( false );
   rectangle4.SetPosition( 130, 8 );
   rectangle4.SetSize( 125, 310 );
   rectangle4.SetRectangleColor( new Color( 237, 216, 216, 73 ) );
   rectangle4.SetBorderColor( new Color( 202, 159, 159, 255 ) );
   rectangle4.SetBorderSize( 2 );
   rectangle4.SetCornerSize( 2 );

   rectangle2 = new VoltageRectangle( "rectangle2", "rectangle2", this );
   AddComponent( rectangle2 );
   rectangle2.SetWantsMouseNotifications( false );
   rectangle2.SetPosition( 3, 8 );
   rectangle2.SetSize( 125, 310 );
   rectangle2.SetRectangleColor( new Color( 224, 216, 216, 73 ) );
   rectangle2.SetBorderColor( new Color( 196, 159, 159, 255 ) );
   rectangle2.SetBorderSize( 2 );
   rectangle2.SetCornerSize( 2 );

   textLabel1 = new VoltageLabel( "textLabel1", "textLabel1", this, "Dual Gate" );
   AddComponent( textLabel1 );
   textLabel1.SetWantsMouseNotifications( false );
   textLabel1.SetPosition( 9, 323 );
   textLabel1.SetSize( 241, 31 );
   textLabel1.SetEditable( false, false );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel1.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel1.SetColor( new Color( 99, 6, 45, 255 ) );
   textLabel1.SetBkColor( new Color( 149, 126, 126, 242 ) );
   textLabel1.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel1.SetBorderSize( 1 );
   textLabel1.SetMultiLineEdit( false );
   textLabel1.SetIsNumberEditor( false );
   textLabel1.SetNumberEditorRange( 0, 100 );
   textLabel1.SetNumberEditorInterval( 1 );
   textLabel1.SetNumberEditorUsesMouseWheel( false );
   textLabel1.SetHasCustomTextHoverColor( false );
   textLabel1.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel1.SetFont( "Georgia", 22, false, false );

   inputJack1 = new VoltageAudioJack( "inputJack1", "inputJack1", this, JackType.JackType_AudioInput );
   AddComponent( inputJack1 );
   inputJack1.SetWantsMouseNotifications( false );
   inputJack1.SetPosition( 18, 245 );
   inputJack1.SetSize( 37, 37 );
   inputJack1.SetSkin( "Dark Jack Straight" );

   outputJack1 = new VoltageAudioJack( "outputJack1", "outputJack1", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack1 );
   outputJack1.SetWantsMouseNotifications( false );
   outputJack1.SetPosition( 78, 245 );
   outputJack1.SetSize( 37, 37 );
   outputJack1.SetSkin( "Dark Jack Straight" );

   triggerJack2 = new VoltageAudioJack( "triggerJack2", "triggerJack2", this, JackType.JackType_AudioInput );
   AddComponent( triggerJack2 );
   triggerJack2.SetWantsMouseNotifications( false );
   triggerJack2.SetPosition( 145, 172 );
   triggerJack2.SetSize( 37, 37 );
   triggerJack2.SetSkin( "Jack Round" );

   outputJack2 = new VoltageAudioJack( "outputJack2", "outputJack2", this, JackType.JackType_AudioOutput );
   AddComponent( outputJack2 );
   outputJack2.SetWantsMouseNotifications( false );
   outputJack2.SetPosition( 203, 245 );
   outputJack2.SetSize( 37, 37 );
   outputJack2.SetSkin( "Dark Jack Straight" );

   triggerJack1 = new VoltageAudioJack( "triggerJack1", "triggerJack1", this, JackType.JackType_AudioInput );
   AddComponent( triggerJack1 );
   triggerJack1.SetWantsMouseNotifications( false );
   triggerJack1.SetPosition( 18, 172 );
   triggerJack1.SetSize( 37, 37 );
   triggerJack1.SetSkin( "Jack Round" );

   envelopeJack1 = new VoltageAudioJack( "envelopeJack1", "envelopeJack1", this, JackType.JackType_AudioInput );
   AddComponent( envelopeJack1 );
   envelopeJack1.SetWantsMouseNotifications( false );
   envelopeJack1.SetPosition( 78, 172 );
   envelopeJack1.SetSize( 37, 37 );
   envelopeJack1.SetSkin( "Jack Round" );

   envelopeJack2 = new VoltageAudioJack( "envelopeJack2", "envelopeJack2", this, JackType.JackType_AudioInput );
   AddComponent( envelopeJack2 );
   envelopeJack2.SetWantsMouseNotifications( false );
   envelopeJack2.SetPosition( 203, 172 );
   envelopeJack2.SetSize( 37, 37 );
   envelopeJack2.SetSkin( "Jack Round" );

   inputJack2 = new VoltageAudioJack( "inputJack2", "inputJack2", this, JackType.JackType_AudioInput );
   AddComponent( inputJack2 );
   inputJack2.SetWantsMouseNotifications( false );
   inputJack2.SetPosition( 145, 245 );
   inputJack2.SetSize( 37, 37 );
   inputJack2.SetSkin( "Dark Jack Straight" );

   shapeKnob1 = new VoltageKnob( "shapeKnob1", "Decay A", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeKnob1 );
   shapeKnob1.SetWantsMouseNotifications( false );
   shapeKnob1.SetPosition( 10, 18 );
   shapeKnob1.SetSize( 47, 47 );
   shapeKnob1.SetSkin( "Classic Gold" );
   shapeKnob1.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeKnob1.SetKnobParams( 215, 145 );
   shapeKnob1.DisplayValueInPercent( false );
   shapeKnob1.SetKnobAdjustsRing( true );

   shapeKnob2 = new VoltageKnob( "shapeKnob2", "Decay B", this, 0.0, 1.0, 0.5 );
   AddComponent( shapeKnob2 );
   shapeKnob2.SetWantsMouseNotifications( false );
   shapeKnob2.SetPosition( 201, 18 );
   shapeKnob2.SetSize( 47, 47 );
   shapeKnob2.SetSkin( "Classic Gold" );
   shapeKnob2.SetRange( 0.0, 1.0, 0.5, false, 0 );
   shapeKnob2.SetKnobParams( 215, 145 );
   shapeKnob2.DisplayValueInPercent( false );
   shapeKnob2.SetKnobAdjustsRing( true );

   colourKnob1 = new VoltageKnob( "colourKnob1", "Color A", this, 0.0, 1.0, 0.5 );
   AddComponent( colourKnob1 );
   colourKnob1.SetWantsMouseNotifications( false );
   colourKnob1.SetPosition( 74, 61 );
   colourKnob1.SetSize( 47, 47 );
   colourKnob1.SetSkin( "Classic Red" );
   colourKnob1.SetRange( 0.0, 1.0, 0.5, false, 0 );
   colourKnob1.SetKnobParams( 215, 145 );
   colourKnob1.DisplayValueInPercent( false );
   colourKnob1.SetKnobAdjustsRing( true );

   colourKnob2 = new VoltageKnob( "colourKnob2", "Color B", this, 0.0, 1.0, 0.5 );
   AddComponent( colourKnob2 );
   colourKnob2.SetWantsMouseNotifications( false );
   colourKnob2.SetPosition( 137, 61 );
   colourKnob2.SetSize( 47, 47 );
   colourKnob2.SetSkin( "Classic Red" );
   colourKnob2.SetRange( 0.0, 1.0, 0.5, false, 0 );
   colourKnob2.SetKnobParams( 215, 145 );
   colourKnob2.DisplayValueInPercent( false );
   colourKnob2.SetKnobAdjustsRing( true );

   levelKnob1 = new VoltageKnob( "levelKnob1", "Level A", this, 0.0, 1.0, 0.25 );
   AddComponent( levelKnob1 );
   levelKnob1.SetWantsMouseNotifications( false );
   levelKnob1.SetPosition( 10, 104 );
   levelKnob1.SetSize( 50, 50 );
   levelKnob1.SetSkin( "TR Large" );
   levelKnob1.SetRange( 0.0, 1.0, 0.25, false, 0 );
   levelKnob1.SetKnobParams( 215, 145 );
   levelKnob1.DisplayValueInPercent( false );
   levelKnob1.SetKnobAdjustsRing( true );

   levelKnob2 = new VoltageKnob( "levelKnob2", "Level B", this, 0.0, 1.0, 0.25 );
   AddComponent( levelKnob2 );
   levelKnob2.SetWantsMouseNotifications( false );
   levelKnob2.SetPosition( 198, 104 );
   levelKnob2.SetSize( 50, 50 );
   levelKnob2.SetSkin( "TR Large" );
   levelKnob2.SetRange( 0.0, 1.0, 0.25, false, 0 );
   levelKnob2.SetKnobParams( 215, 145 );
   levelKnob2.DisplayValueInPercent( false );
   levelKnob2.SetKnobAdjustsRing( true );

   textLabel5 = new VoltageLabel( "textLabel5", "textLabel5", this, "In" );
   AddComponent( textLabel5 );
   textLabel5.SetWantsMouseNotifications( false );
   textLabel5.SetPosition( 11, 287 );
   textLabel5.SetSize( 51, 17 );
   textLabel5.SetEditable( false, false );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel5.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel5.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel5.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel5.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel5.SetBorderSize( 1 );
   textLabel5.SetMultiLineEdit( false );
   textLabel5.SetIsNumberEditor( false );
   textLabel5.SetNumberEditorRange( 0, 100 );
   textLabel5.SetNumberEditorInterval( 1 );
   textLabel5.SetNumberEditorUsesMouseWheel( false );
   textLabel5.SetHasCustomTextHoverColor( false );
   textLabel5.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel5.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel6 = new VoltageLabel( "textLabel6", "textLabel6", this, "Out" );
   AddComponent( textLabel6 );
   textLabel6.SetWantsMouseNotifications( false );
   textLabel6.SetPosition( 71, 287 );
   textLabel6.SetSize( 51, 17 );
   textLabel6.SetEditable( false, false );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel6.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel6.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel6.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel6.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel6.SetBorderSize( 1 );
   textLabel6.SetMultiLineEdit( false );
   textLabel6.SetIsNumberEditor( false );
   textLabel6.SetNumberEditorRange( 0, 100 );
   textLabel6.SetNumberEditorInterval( 1 );
   textLabel6.SetNumberEditorUsesMouseWheel( false );
   textLabel6.SetHasCustomTextHoverColor( false );
   textLabel6.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel6.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel7 = new VoltageLabel( "textLabel7", "textLabel7", this, "In" );
   AddComponent( textLabel7 );
   textLabel7.SetWantsMouseNotifications( false );
   textLabel7.SetPosition( 138, 287 );
   textLabel7.SetSize( 51, 17 );
   textLabel7.SetEditable( false, false );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel7.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel7.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel7.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel7.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel7.SetBorderSize( 1 );
   textLabel7.SetMultiLineEdit( false );
   textLabel7.SetIsNumberEditor( false );
   textLabel7.SetNumberEditorRange( 0, 100 );
   textLabel7.SetNumberEditorInterval( 1 );
   textLabel7.SetNumberEditorUsesMouseWheel( false );
   textLabel7.SetHasCustomTextHoverColor( false );
   textLabel7.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel7.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel8 = new VoltageLabel( "textLabel8", "textLabel8", this, "Out" );
   AddComponent( textLabel8 );
   textLabel8.SetWantsMouseNotifications( false );
   textLabel8.SetPosition( 196, 287 );
   textLabel8.SetSize( 51, 17 );
   textLabel8.SetEditable( false, false );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel8.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel8.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel8.SetBkColor( new Color( 217, 185, 185, 132 ) );
   textLabel8.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel8.SetBorderSize( 1 );
   textLabel8.SetMultiLineEdit( false );
   textLabel8.SetIsNumberEditor( false );
   textLabel8.SetNumberEditorRange( 0, 100 );
   textLabel8.SetNumberEditorInterval( 1 );
   textLabel8.SetNumberEditorUsesMouseWheel( false );
   textLabel8.SetHasCustomTextHoverColor( false );
   textLabel8.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel8.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel9 = new VoltageLabel( "textLabel9", "textLabel9", this, "Trigger" );
   AddComponent( textLabel9 );
   textLabel9.SetWantsMouseNotifications( false );
   textLabel9.SetPosition( 11, 214 );
   textLabel9.SetSize( 51, 17 );
   textLabel9.SetEditable( false, false );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel9.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel9.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel9.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel9.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel9.SetBorderSize( 1 );
   textLabel9.SetMultiLineEdit( false );
   textLabel9.SetIsNumberEditor( false );
   textLabel9.SetNumberEditorRange( 0, 100 );
   textLabel9.SetNumberEditorInterval( 1 );
   textLabel9.SetNumberEditorUsesMouseWheel( false );
   textLabel9.SetHasCustomTextHoverColor( false );
   textLabel9.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel9.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel10 = new VoltageLabel( "textLabel10", "textLabel10", this, "Envelope" );
   AddComponent( textLabel10 );
   textLabel10.SetWantsMouseNotifications( false );
   textLabel10.SetPosition( 71, 214 );
   textLabel10.SetSize( 51, 17 );
   textLabel10.SetEditable( false, false );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel10.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel10.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel10.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel10.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel10.SetBorderSize( 1 );
   textLabel10.SetMultiLineEdit( false );
   textLabel10.SetIsNumberEditor( false );
   textLabel10.SetNumberEditorRange( 0, 100 );
   textLabel10.SetNumberEditorInterval( 1 );
   textLabel10.SetNumberEditorUsesMouseWheel( false );
   textLabel10.SetHasCustomTextHoverColor( false );
   textLabel10.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel10.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel11 = new VoltageLabel( "textLabel11", "textLabel11", this, "Envelope" );
   AddComponent( textLabel11 );
   textLabel11.SetWantsMouseNotifications( false );
   textLabel11.SetPosition( 196, 214 );
   textLabel11.SetSize( 51, 17 );
   textLabel11.SetEditable( false, false );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel11.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel11.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel11.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel11.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel11.SetBorderSize( 1 );
   textLabel11.SetMultiLineEdit( false );
   textLabel11.SetIsNumberEditor( false );
   textLabel11.SetNumberEditorRange( 0, 100 );
   textLabel11.SetNumberEditorInterval( 1 );
   textLabel11.SetNumberEditorUsesMouseWheel( false );
   textLabel11.SetHasCustomTextHoverColor( false );
   textLabel11.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel11.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel12 = new VoltageLabel( "textLabel12", "textLabel12", this, "Trigger" );
   AddComponent( textLabel12 );
   textLabel12.SetWantsMouseNotifications( false );
   textLabel12.SetPosition( 138, 214 );
   textLabel12.SetSize( 51, 17 );
   textLabel12.SetEditable( false, false );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel12.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel12.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel12.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel12.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel12.SetBorderSize( 1 );
   textLabel12.SetMultiLineEdit( false );
   textLabel12.SetIsNumberEditor( false );
   textLabel12.SetNumberEditorRange( 0, 100 );
   textLabel12.SetNumberEditorInterval( 1 );
   textLabel12.SetNumberEditorUsesMouseWheel( false );
   textLabel12.SetHasCustomTextHoverColor( false );
   textLabel12.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel12.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel13 = new VoltageLabel( "textLabel13", "textLabel13", this, "Decay" );
   AddComponent( textLabel13 );
   textLabel13.SetWantsMouseNotifications( false );
   textLabel13.SetPosition( 64, 31 );
   textLabel13.SetSize( 51, 17 );
   textLabel13.SetEditable( false, false );
   textLabel13.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel13.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel13.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel13.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel13.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel13.SetBorderSize( 1 );
   textLabel13.SetMultiLineEdit( false );
   textLabel13.SetIsNumberEditor( false );
   textLabel13.SetNumberEditorRange( 0, 100 );
   textLabel13.SetNumberEditorInterval( 1 );
   textLabel13.SetNumberEditorUsesMouseWheel( false );
   textLabel13.SetHasCustomTextHoverColor( false );
   textLabel13.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel13.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel14 = new VoltageLabel( "textLabel14", "textLabel14", this, "Level" );
   AddComponent( textLabel14 );
   textLabel14.SetWantsMouseNotifications( false );
   textLabel14.SetPosition( 67, 120 );
   textLabel14.SetSize( 51, 17 );
   textLabel14.SetEditable( false, false );
   textLabel14.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel14.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel14.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel14.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel14.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel14.SetBorderSize( 1 );
   textLabel14.SetMultiLineEdit( false );
   textLabel14.SetIsNumberEditor( false );
   textLabel14.SetNumberEditorRange( 0, 100 );
   textLabel14.SetNumberEditorInterval( 1 );
   textLabel14.SetNumberEditorUsesMouseWheel( false );
   textLabel14.SetHasCustomTextHoverColor( false );
   textLabel14.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel14.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel15 = new VoltageLabel( "textLabel15", "textLabel15", this, "Color" );
   AddComponent( textLabel15 );
   textLabel15.SetWantsMouseNotifications( false );
   textLabel15.SetPosition( 16, 75 );
   textLabel15.SetSize( 51, 17 );
   textLabel15.SetEditable( false, false );
   textLabel15.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel15.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel15.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel15.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel15.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel15.SetBorderSize( 1 );
   textLabel15.SetMultiLineEdit( false );
   textLabel15.SetIsNumberEditor( false );
   textLabel15.SetNumberEditorRange( 0, 100 );
   textLabel15.SetNumberEditorInterval( 1 );
   textLabel15.SetNumberEditorUsesMouseWheel( false );
   textLabel15.SetHasCustomTextHoverColor( false );
   textLabel15.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel15.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel16 = new VoltageLabel( "textLabel16", "textLabel16", this, "Level" );
   AddComponent( textLabel16 );
   textLabel16.SetWantsMouseNotifications( false );
   textLabel16.SetPosition( 140, 120 );
   textLabel16.SetSize( 51, 17 );
   textLabel16.SetEditable( false, false );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel16.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel16.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel16.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel16.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel16.SetBorderSize( 1 );
   textLabel16.SetMultiLineEdit( false );
   textLabel16.SetIsNumberEditor( false );
   textLabel16.SetNumberEditorRange( 0, 100 );
   textLabel16.SetNumberEditorInterval( 1 );
   textLabel16.SetNumberEditorUsesMouseWheel( false );
   textLabel16.SetHasCustomTextHoverColor( false );
   textLabel16.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel16.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel17 = new VoltageLabel( "textLabel17", "textLabel17", this, "Color" );
   AddComponent( textLabel17 );
   textLabel17.SetWantsMouseNotifications( false );
   textLabel17.SetPosition( 191, 75 );
   textLabel17.SetSize( 51, 17 );
   textLabel17.SetEditable( false, false );
   textLabel17.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel17.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel17.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel17.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel17.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel17.SetBorderSize( 1 );
   textLabel17.SetMultiLineEdit( false );
   textLabel17.SetIsNumberEditor( false );
   textLabel17.SetNumberEditorRange( 0, 100 );
   textLabel17.SetNumberEditorInterval( 1 );
   textLabel17.SetNumberEditorUsesMouseWheel( false );
   textLabel17.SetHasCustomTextHoverColor( false );
   textLabel17.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel17.SetFont( "<Sans-Serif>", 14, false, false );

   textLabel18 = new VoltageLabel( "textLabel18", "textLabel18", this, "Decay" );
   AddComponent( textLabel18 );
   textLabel18.SetWantsMouseNotifications( false );
   textLabel18.SetPosition( 143, 31 );
   textLabel18.SetSize( 51, 17 );
   textLabel18.SetEditable( false, false );
   textLabel18.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   textLabel18.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   textLabel18.SetColor( new Color( 0, 0, 0, 255 ) );
   textLabel18.SetBkColor( new Color( 217, 185, 185, 160 ) );
   textLabel18.SetBorderColor( new Color( 0, 0, 0, 0 ) );
   textLabel18.SetBorderSize( 1 );
   textLabel18.SetMultiLineEdit( false );
   textLabel18.SetIsNumberEditor( false );
   textLabel18.SetNumberEditorRange( 0, 100 );
   textLabel18.SetNumberEditorInterval( 1 );
   textLabel18.SetNumberEditorUsesMouseWheel( false );
   textLabel18.SetHasCustomTextHoverColor( false );
   textLabel18.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   textLabel18.SetFont( "<Sans-Serif>", 14, false, false );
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


   StartGuiUpdateTimer();  

   // myEngine = new GateFramework();
   // EngineFrame = myEngine.newFrame();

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
      }
      break;
   
      case Slider_Changed:   // doubleValue is the new slider value
      {
      }
      break;
   
      case Button_Changed:   // doubleValue is the new button/toggle button value
      {
      }
      break;
   
      case Switch_Changed:   // doubleValue is the new switch value
      {
      }
      break;
   
      case Jack_Connected:   // longValue is the new cable ID
      {
      }
      break;
   
      case Jack_Disconnected:   // All cables have been disconnected from this jack
      {
      }
      break;
   
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         // debugText1.SetText("->" + macroosc.getDebugValDigi());
         // textLabel1.SetText("SR: " + Values.SampleRate);
         // textLabel2.SetText(" " +  myEngine.getDebugVal());
         
         // meter1.SetValue(myEngine.adc_feedback_[0]);
         // meter2.SetValue(myEngine.adc_feedback_[1]);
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
      }
      break;
   
      case Object_LeftButtonUp:   // called when user releases left mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
      }
      break;
   
      case Object_RightButtonDown:   // called when user releases right mouse button on an object that receives mouse notifications. 'object' parameter is a VoltageMouseKeyFlags object.
      {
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
      }
      break;
   
      case VariationListChanged:   // sent when a variation gets added, deleted, or renamed, or the variations list gets reordered
      {
      }
      break;
   
      case Key_Press:     // sent when module has keyboard focus and a key is pressed; object is a VoltageKeyPressInfo object
      {
      }
      break;
   
      case Reset:    // sent when the module has been reset to default settings
      {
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

   EngineFrame.ch1.signal_in_connected = inputJack1.IsConnected();
	EngineFrame.ch1.envelope_cv_connected  = envelopeJack1.IsConnected();
   EngineFrame.ch2.signal_in_connected = inputJack2.IsConnected();
	EngineFrame.ch2.envelope_cv_connected  = envelopeJack2.IsConnected();

   EngineFrame.ch1.shape_knob = (float) shapeKnob1.GetValue();
   EngineFrame.ch2.shape_knob = (float) shapeKnob2.GetValue();

   EngineFrame.ch1.colour_knob = (float) colourKnob1.GetValue();
   EngineFrame.ch2.colour_knob = (float) colourKnob2.GetValue();


   EngineFrame.ch1.level_knob = (float) levelKnob1.GetValue();
   EngineFrame.ch2.level_knob = (float) levelKnob2.GetValue();

	EngineFrame.ch1.trigger_in = (float) triggerJack1.GetValue();
	EngineFrame.ch1.signal_in = inputJack1.GetValue() * onedfive;
	EngineFrame.ch1.level_cv  = 2.0f * (float) envelopeJack1.GetValue() * onedfive;

	EngineFrame.ch2.trigger_in = (float) triggerJack2.GetValue();
	EngineFrame.ch2.signal_in = inputJack2.GetValue() * onedfive;
	EngineFrame.ch2.level_cv  = 2.0f * (float) envelopeJack2.GetValue() * onedfive;

   myEngine.processFrame(EngineFrame);

   short NoiseFloor = MyUtilities.GetRandomShort();
   
   int IntSample1 = ((int) (EngineFrame.ch1.signal_out) << 16) | ((int) (NoiseFloor) & 0xFFFF);
   double outSample1 = (double) IntSample1 * fived7FFFFFFF;

   int IntSample2 = ((int) (EngineFrame.ch2.signal_out) << 16) | ((int) (NoiseFloor) & 0xFFFF);
   double outSample2 = (double) IntSample2 * fived7FFFFFFF;

   outputJack1.SetValue(outSample1);
   outputJack2.SetValue(outSample2);
      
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



   return null;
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
private VoltageLabel textLabel18;
private VoltageLabel textLabel17;
private VoltageLabel textLabel16;
private VoltageLabel textLabel15;
private VoltageLabel textLabel14;
private VoltageLabel textLabel13;
private VoltageLabel textLabel12;
private VoltageLabel textLabel11;
private VoltageLabel textLabel10;
private VoltageLabel textLabel9;
private VoltageLabel textLabel8;
private VoltageLabel textLabel7;
private VoltageLabel textLabel6;
private VoltageLabel textLabel5;
private VoltageKnob levelKnob2;
private VoltageKnob levelKnob1;
private VoltageKnob colourKnob2;
private VoltageKnob colourKnob1;
private VoltageKnob shapeKnob2;
private VoltageKnob shapeKnob1;
private VoltageAudioJack inputJack2;
private VoltageAudioJack envelopeJack2;
private VoltageAudioJack envelopeJack1;
private VoltageAudioJack triggerJack1;
private VoltageAudioJack outputJack2;
private VoltageAudioJack triggerJack2;
private VoltageAudioJack outputJack1;
private VoltageAudioJack inputJack1;
private VoltageLabel textLabel1;
private VoltageRectangle rectangle2;
private VoltageRectangle rectangle4;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here

private final float fived7FFFFFFF = 5.0f / 0x7FFFFFFF;
private final float onedfive = 1.0f / 5.0f;

private DSPUtilities MyUtilities = new DSPUtilities();

double debugVal1 = 0.0f;
double debugVal2 = 0.0f;
double debugVal3 = 0.0f;
double debugVal4 = 0.0f;

private GateFramework myEngine                     = new GateFramework();
private GateFramework.Frame EngineFrame            = myEngine.new Frame();



//[/user-code-and-variables]
}

 