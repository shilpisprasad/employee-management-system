import { NavigationContainer } from '@react-navigation/native'
import { createNativeStackNavigator } from '@react-navigation/native-stack'
import Toast from 'react-native-toast-message'
import LoginScreen from './screens/LoginScreen'
import OTPScreen from './screens/OTPScreen'
import SignUp from './screens/SignUp'
import EmployeeHome from './screens/EmployeeHome'
const Stack = createNativeStackNavigator()

export default function App() {
  return (
          <NavigationContainer>  
            <Stack.Navigator screenOptions={{ headerShown: false }}>
              <Stack.Screen name="LoginScreen" component={LoginScreen}/>
              <Stack.Screen name="OTPScreen" component={OTPScreen}/>
              <Stack.Screen name="SignUp" component={SignUp}/>
              <Stack.Screen name="EmployeeHome" component={EmployeeHome}/>

            </Stack.Navigator>
            <Toast />
          </NavigationContainer>  
  )
}
