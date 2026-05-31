import { StyleSheet } from 'react-native';

export const styles = StyleSheet.create({
  background: {
    flex: 1,
    width: '100%',
    height: '100%',
  },
  container: {
    flex: 1,
    backgroundColor: 'transparent',
    padding: 20,
    justifyContent: 'center',
  },
  loginBox: {
    backgroundColor: 'rgba(255, 255, 255, 0.88)',
    borderRadius: 16,
    padding: 22,
  },
  title: {
    fontSize: 24,
    fontWeight: 'bold',
    marginBottom: 24,
    alignSelf: 'center',
    textAlign: 'center',
    color: '#2c4e52',
  },
  img1: {
    width: 80,
    height: 80,
    alignSelf: 'center',
    marginBottom: 10,
    tintColor: '#377479',
  },
  
  toggleRow: { flexDirection: 'row', marginBottom: 26, width: '100%', borderRadius: 10 },
  toggleBtn: {
    flex: 1,
    padding: 12,
    backgroundColor: '#eee',
    marginHorizontal: 5,
    borderRadius: 10,
    alignItems: 'center',
  },
  activeBtn: { backgroundColor: '#377479' },
  toggleText: { color: '#615d5d' },
  activeText: { color: '#fff' },
  input: {
    width: '100%',
    borderWidth: 1,
    borderColor: '#d0d0d0',
    padding: 14,
    borderRadius: 12,
    marginBottom: 16,
  },
  button: {
    backgroundColor: '#377479',
    width: '100%',
    padding: 15,
    borderRadius: 12,
    alignItems: 'center',
  },
  buttonText: { color: '#fff', fontSize: 16, fontWeight: 'bold' },
  signin: {
    color: '#377479',
    fontSize: 16,
    fontWeight: '600',
    alignSelf: 'center',
    marginTop: 24,
    
  },
  boldText:{color: '#377479', fontSize: 20 , fontWeight: 'bold', padding: 10 },
  normalText:{color: '#377479', fontSize: 15 , fontWeight: 'bold', padding: 6 },
  errorText: {
    color: 'red',
    fontSize: 12,
    marginTop: -8,      
    marginBottom: 8
  },
  inputError: {
    borderColor: 'red', 
    borderWidth: 1},
    
  headerView: {
      flex: 1,
      alignItems: 'center',     
      justifyContent: 'center',
      // backgroundColor: 'rgba(14, 11, 11, 0.88)',
      // borderRadius: 16,
      marginTop: 42,
        gap: 2,  
  },
    Avtar:{   
      borderRadius:45,
      backgroundColor:'rgb(55, 116, 121)' ,
      width: 90,
      height: 90,
      alignItems: 'center',
      justifyContent: 'center',
    },
    AvtarText:{
      fontSize: 28,
      fontWeight: '500',
      color: '#edf2f3a9'
    },
    normalText1:{color: '#377479', fontSize: 15 , fontWeight: 'bold' },
EmployeeText:{
    fontSize: 25,
    fontWeight: 'bold',
    color: '#01080c9f',

},
activeBadge:{
    borderRadius:30,
    paddingHorizontal: 18, 
    paddingVertical: 4, 
     borderWidth: 1,
     borderColor: 'rgba(27, 247, 64, 0.9)',
     alignItems: 'center',
     marginTop: 2,  
},

heading:{
   color:'#fff',
   fontSize:22,
   fontWeight:'bold',
   marginBottom:20,
   alignSelf:'center'
},

detailRow:{
   flexDirection:'row',
   justifyContent:'space-between',
   marginBottom:14,
   borderBottomWidth:0.5,
   borderBottomColor:'rgba(255,255,255,0.2)',
   paddingBottom:6
},

label:{
   color:'rgba(255,255,255,0.7)',
   fontSize:15,
},

value:{
   color:'#fff',
   fontSize:15,
   fontWeight:'600'
},
attendence:{
                        backgroundColor: '#2d8cff',
                        padding: 12,
                        margin: 15,
                        borderRadius: 8,
                        alignItems: 'center'
},

calander:{
                            flex: 1,
                            justifyContent: 'center',
                            backgroundColor: 'rgba(0,0,0,0.5)'
                        },
calendermain:{
                                                    margin: 20,
                                                    backgroundColor: 'white',
                                                    borderRadius: 10,
                                                    padding: 15
                                                },
calenderHeader:{
                fontSize: 20,
                fontWeight: 'bold',
                marginBottom: 10
            },
clenderclose:{
                                    backgroundColor: '#ff4444',
                                    padding: 10,
                                    marginTop: 15,
                                    borderRadius: 8
                                },
clenderclosetext:{
                                    color: 'white',
                                    textAlign: 'center'
                                },
head:{
   width: '100%',
   height: 100,
    backgroundColor: '#f7fffc',
    padding: 5,
    elevation: 5,

   flexDirection: 'row',
   justifyContent: 'space-between',

   alignItems: 'flex-end',
},
profile:{
    width: 44,
    height: 42,
    borderRadius: 22,
  },
  
menu:{
    width: 40,
    height: 40,
    
  },
border:{
  flex:1,
  width: '100%',
  borderRadius:14,
  justifyContent: 'space-between',
  padding:10,
 backgroundColor: '#46b2c057',
 marginBottom:10,
},
scroll:{
  flex:6
},
employeeList:{backgroundColor: 'rgba(26, 14, 4, 0.43)',
              borderRadius: 16, 
              padding: 10,
              margin: 2,
               flexDirection: 'row',
               alignItems:'center'
            },
simpleHead:{fontSize:16, color:'#0608069f', fontWeight: 'bold'  },
row:{
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
},
});
