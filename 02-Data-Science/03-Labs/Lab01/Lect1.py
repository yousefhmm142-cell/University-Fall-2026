#%%
x = 2
y = 10
z=x+y
print(x,"+",y,"=",z)
#%%

print(x,"/",y,"=",x / y)
#%%
print(x // y)
#%%
print(x % y)
print(x ** y)
#############################################


#%%
import numpy as np
import pandas as pd
import statistics
import matplotlib.pyplot as plt
#%%
#%%
data = [[10, 18, 11], [13, 15, 8], [9, 20, 3]]
df = pd.DataFrame(data)
print(df.describe())
#%%
import numpy as np
import pandas as pd
import statistics
data = pd.DataFrame({
'Gender': ['f', 'f', 'm', 'f', 'm','m', 'f', 'm', 'f', 'm', 'm'],
'TV': [3.4, 3.5, 2.6, 4.7, 4.1, 4.1,5.1, 3.9, 3.7, 2.1,4.3]})
grouped = data.groupby('Gender')
print(data)
#%%
print(grouped.describe())
#%%
df_female = grouped.get_group('f')
print(df_female)
#%%
values_female = grouped.get_group('f').values
print(values_female)
print(df_female.describe())
#%%


