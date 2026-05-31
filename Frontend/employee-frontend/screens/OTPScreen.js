import { Text, View, TextInput, TouchableOpacity, ImageBackground, Image, Alert } from 'react-native';
import Toast from 'react-native-toast-message'
import {  useState } from 'react';
import { styles } from '../styles';       
import { verifyOTP } from '../api/authApi'; 
import { getHomeData } from '../api/authApi';

export default function OTPScreen({ navigation ,route }) {
const { contect_no, role } = route.params 
const[OTP, setOTP]= useState('')
const [error, setError] = useState('') 
const [loading, setLoading] = useState(false)
    async function OTPverify() {
        setError('')
        if (OTP === '')  {
            setError('Please enter OTP')
            return  
        }
        if (OTP.length !== 4) {
            setError('invalid OTP')
            return
        }
        setLoading(true)
        try{
            const msg_token= await verifyOTP(contect_no, role, OTP)
            Toast.show({  type: 'success', text1: msg_token.message, visibilityTime: 2000})
            const data = await getHomeData(msg_token.data, role)
            if(role.toLowerCase() == "admin"){
                 console.log(data)
                 navigation.navigate('HomeScreen', {token: msg_token.data, homeData: data});
            }
            else{
                console.log(data)
               navigation.navigate('EmployeeHome', {token: msg_token.data, homeData: data});
            }
        }
        catch(err){
            setError(err.message)
        }
         setLoading(false)
    }
return (
    <ImageBackground source={require('../assets/bg.jpg')} style={styles.background}>         
        <View style={styles.container}>
        <View style={styles.loginBox}>
          <Text style={styles.title}>Employee & Project Management</Text>
          <Image source={require('../assets/p1.png')} style={styles.img1} resizeMode="contain" />
            <Text style={styles.boldText}>Enter OTP</Text>
            <TextInput  style={styles.input} placeholder='OTP' placeholderTextColor="#7f8c8d" keyboardType="numeric"
                     maxLength={4} value={OTP}  onChangeText={setOTP}/>
            {error !== '' &&
            <Text style={{ color: 'red', marginBottom: 10 }}>{error}</Text>
            }
           
            <TouchableOpacity style={styles.button} onPress={OTPverify} disabled={loading}>
                <Text style={styles.buttonText}>
                    {loading ? 'loading..': 'verify OTP'}
                </Text>
            </TouchableOpacity>
            
        </View>
    </View>
    </ImageBackground>
)
}
